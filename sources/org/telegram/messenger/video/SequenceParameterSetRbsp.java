package org.telegram.messenger.video;

import java.io.InputStream;
import java.lang.reflect.Array;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class SequenceParameterSetRbsp {
    public int bit_depth_chroma_minus8;
    public int bit_depth_luma_minus8;
    public int chroma_format_idc;
    public long general_constraint_indicator_flags;
    public byte general_level_idc;
    public long general_profile_compatibility_flags;
    public int general_profile_idc;
    public int general_profile_space;
    public boolean general_tier_flag;
    public int pic_height_in_luma_samples;
    public int pic_width_in_luma_samples;
    public int sps_max_sub_layers_minus1;
    public boolean sps_temporal_id_nesting_flag;

    public SequenceParameterSetRbsp(InputStream inputStream) {
        l81 l81Var = new l81();
        vm1 vm1Var = new vm1((byte) 0);
        vm1Var.b = new char[50];
        l81Var.e = vm1Var;
        l81Var.a = inputStream;
        l81Var.b = inputStream.read();
        l81Var.c = inputStream.read();
        l81Var.d(4, "sps_video_parameter_set_id");
        this.sps_max_sub_layers_minus1 = (int) l81Var.d(3, "sps_max_sub_layers_minus1");
        l81Var.b("sps_temporal_id_nesting_flag");
        profile_tier_level(this.sps_max_sub_layers_minus1, l81Var);
        l81Var.e("sps_seq_parameter_set_id");
        int e = l81Var.e("chroma_format_idc");
        this.chroma_format_idc = e;
        if (e == 3) {
            l81Var.a();
        }
        this.pic_width_in_luma_samples = l81Var.e("pic_width_in_luma_samples");
        this.pic_height_in_luma_samples = l81Var.e("pic_width_in_luma_samples");
        if (l81Var.b("conformance_window_flag")) {
            l81Var.e("conf_win_left_offset");
            l81Var.e("conf_win_right_offset");
            l81Var.e("conf_win_top_offset");
            l81Var.e("conf_win_bottom_offset");
        }
        this.bit_depth_luma_minus8 = l81Var.e("bit_depth_luma_minus8");
        this.bit_depth_chroma_minus8 = l81Var.e("bit_depth_chroma_minus8");
        int e2 = l81Var.e("log2_max_pic_order_cnt_lsb_minus4");
        boolean b = l81Var.b("sps_sub_layer_ordering_info_present_flag");
        int i = this.sps_max_sub_layers_minus1;
        int i2 = (i - (b ? 0 : i)) + 1;
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        int[] iArr3 = new int[i2];
        for (i = b ? 0 : i; i <= this.sps_max_sub_layers_minus1; i++) {
            iArr[i] = l81Var.e("sps_max_dec_pic_buffering_minus1[" + i + "]");
            iArr2[i] = l81Var.e("sps_max_num_reorder_pics[" + i + "]");
            iArr3[i] = l81Var.e("sps_max_latency_increase_plus1[" + i + "]");
        }
        l81Var.e("log2_min_luma_coding_block_size_minus3");
        l81Var.e("log2_diff_max_min_luma_coding_block_size");
        l81Var.e("log2_min_transform_block_size_minus2");
        l81Var.e("log2_diff_max_min_transform_block_size");
        l81Var.e("max_transform_hierarchy_depth_inter");
        l81Var.e("max_transform_hierarchy_depth_intra");
        if (l81Var.b("scaling_list_enabled_flag") && l81Var.b("sps_scaling_list_data_present_flag")) {
            skip_scaling_list_data(l81Var);
        }
        l81Var.b("amp_enabled_flag");
        l81Var.b("sample_adaptive_offset_enabled_flag");
        if (l81Var.b("pcm_enabled_flag")) {
            l81Var.d(4, "pcm_sample_bit_depth_luma_minus1");
            l81Var.d(4, "pcm_sample_bit_depth_chroma_minus1");
            l81Var.e("log2_min_pcm_luma_coding_block_size_minus3");
            l81Var.e("log2_diff_max_min_pcm_luma_coding_block_size");
            l81Var.b("pcm_loop_filter_disabled_flag");
        }
        parse_short_term_ref_pic_sets(l81Var.e("num_short_term_ref_pic_sets"), l81Var);
        if (l81Var.b("long_term_ref_pics_present_flag")) {
            int e3 = l81Var.e("num_long_term_ref_pics_sps");
            int[] iArr4 = new int[e3];
            boolean[] zArr = new boolean[e3];
            for (int i3 = 0; i3 < e3; i3++) {
                iArr4[i3] = (int) l81Var.d(e2 + 4, "lt_ref_pic_poc_lsb_sps[" + i3 + "]");
                zArr[i3] = l81Var.b("used_by_curr_pic_lt_sps_flag[" + i3 + "]");
            }
        }
        l81Var.b("sps_temporal_mvp_enabled_flag");
        l81Var.b("strong_intra_smoothing_enabled_flag");
    }

    private void parse_short_term_ref_pic_sets(int i, l81 l81Var) {
        long[] jArr = new long[i];
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 == 0 || l81Var.a() != 1) {
                long e = l81Var.e("num_positive_pics") + l81Var.e("num_negative_pics");
                jArr[i2] = e;
                for (long j = 0; j < e; j++) {
                    l81Var.e("delta_poc_s0/1_minus1");
                    l81Var.b("used_by_curr_pic_s0/1_flag");
                }
            } else {
                l81Var.b("delta_rps_sign");
                l81Var.e("abs_delta_rps_minus1");
                jArr[i2] = 0;
                for (int i3 = 0; i3 <= jArr[i2 - 1]; i3++) {
                    boolean z = l81Var.a() == 1;
                    boolean z2 = !z && l81Var.a() == 1;
                    if (z || z2) {
                        jArr[i2] = jArr[i2] + 1;
                    }
                }
            }
        }
    }

    private void profile_tier_level(int i, l81 l81Var) {
        boolean[] zArr;
        long[] jArr;
        int[] iArr;
        boolean[] zArr2;
        int i2 = i;
        long d = l81Var.d(2, "general_profile_space");
        InputStream inputStream = l81Var.a;
        this.general_profile_space = (int) d;
        this.general_tier_flag = l81Var.b("general_tier_flag");
        this.general_profile_idc = (int) l81Var.d(5, "general_profile_idc");
        this.general_profile_compatibility_flags = l81Var.c(32);
        this.general_constraint_indicator_flags = l81Var.c(48);
        if (l81Var.d > 0) {
            l81Var.b = l81Var.c;
            l81Var.c = inputStream.read();
            l81Var.d = 0;
        }
        int i3 = l81Var.b;
        l81Var.b = l81Var.c;
        l81Var.c = inputStream.read();
        l81Var.d = 0;
        this.general_level_idc = (byte) i3;
        boolean[] zArr3 = new boolean[i2];
        boolean[] zArr4 = new boolean[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            zArr3[i4] = l81Var.b("sub_layer_profile_present_flag[" + i4 + "]");
            zArr4[i4] = l81Var.b("sub_layer_level_present_flag[" + i4 + "]");
        }
        if (i2 > 0) {
            int[] iArr2 = new int[8];
            for (int i5 = i2; i5 < 8; i5++) {
                iArr2[i5] = (int) l81Var.d(2, "reserved_zero_2bits[" + i5 + "]");
            }
        }
        int[] iArr3 = new int[i2];
        boolean[] zArr5 = new boolean[i2];
        int[] iArr4 = new int[i2];
        boolean[][] zArr6 = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, i2, 32);
        boolean[] zArr7 = new boolean[i2];
        boolean[] zArr8 = new boolean[i2];
        boolean[] zArr9 = new boolean[i2];
        boolean[] zArr10 = new boolean[i2];
        long[] jArr2 = new long[i2];
        int[] iArr5 = new int[i2];
        int i6 = 0;
        while (i6 < i2) {
            if (zArr3[i6]) {
                zArr = zArr3;
                jArr = jArr2;
                iArr = iArr5;
                iArr3[i6] = (int) l81Var.d(2, "sub_layer_profile_space[" + i6 + "]");
                zArr5[i6] = l81Var.b("sub_layer_tier_flag[" + i6 + "]");
                iArr4[i6] = (int) l81Var.d(5, "sub_layer_profile_idc[" + i6 + "]");
                for (int i7 = 0; i7 < 32; i7++) {
                    zArr6[i6][i7] = l81Var.b("sub_layer_profile_compatibility_flag[" + i6 + "][" + i7 + "]");
                }
                zArr7[i6] = l81Var.b("sub_layer_progressive_source_flag[" + i6 + "]");
                zArr8[i6] = l81Var.b("sub_layer_interlaced_source_flag[" + i6 + "]");
                zArr9[i6] = l81Var.b("sub_layer_non_packed_constraint_flag[" + i6 + "]");
                zArr10[i6] = l81Var.b("sub_layer_frame_only_constraint_flag[" + i6 + "]");
                jArr[i6] = l81Var.c(44);
            } else {
                zArr = zArr3;
                jArr = jArr2;
                iArr = iArr5;
            }
            if (zArr4[i6]) {
                zArr2 = zArr10;
                iArr[i6] = (int) l81Var.d(8, "sub_layer_level_idc[" + i6 + "]");
            } else {
                zArr2 = zArr10;
            }
            i6++;
            i2 = i;
            zArr10 = zArr2;
            jArr2 = jArr;
            zArr3 = zArr;
            iArr5 = iArr;
        }
    }

    private static void skip_scaling_list_data(l81 l81Var) {
        int i = 0;
        while (i < 4) {
            int i2 = 0;
            while (true) {
                if (i2 < (i == 3 ? 2 : 6)) {
                    if (l81Var.a() == 1) {
                        l81Var.e("scaling_list_pred_matrix_id_delta");
                    } else {
                        int min = Math.min(64, 1 << ((i << 1) + 4));
                        if (i > 1) {
                            l81Var.e("scaling_list_dc_coef_minus8");
                        }
                        for (int i3 = 0; i3 < min; i3++) {
                            l81Var.e("scaling_list_delta_coef");
                        }
                    }
                    i2++;
                }
            }
            i++;
        }
    }
}

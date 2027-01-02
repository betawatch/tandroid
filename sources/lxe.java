// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lxe extends z79 {
    public final Context c;
    public final ArrayList d;
    public final boolean e;
    public final /* synthetic */ oxe f;

    public lxe(oxe oxeVar, Context context) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        long j;
        int i18;
        ms0 ms0Var;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        this.f = oxeVar;
        byte b = oxeVar.b;
        boolean z = b == 0 && Utilities.b.nextInt(100) <= 1;
        this.e = z;
        this.c = context;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int i27 = currentTimeMillis - 3600;
        if (b == 2) {
            if (oxeVar.O1 >= 0) {
                lgc lgcVar = new lgc();
                if (oxeVar.G1 instanceof b5g) {
                    lgcVar.message = md6.M0(2131753701, null);
                } else {
                    lgcVar.message = md6.M0(2131753693, null);
                }
                lgcVar.date = currentTimeMillis - 3540;
                lgcVar.dialog_id = 1L;
                lgcVar.flags = jq7.h4;
                lgcVar.id = 1;
                lgcVar.media = new nec();
                lgcVar.out = true;
                umc umcVar = new umc();
                lgcVar.from_id = umcVar;
                i24 = ((e) oxeVar).currentAccount;
                umcVar.user_id = yhf.h(i24).e();
                umc umcVar2 = new umc();
                lgcVar.peer_id = umcVar2;
                i25 = ((e) oxeVar).currentAccount;
                umcVar2.user_id = yhf.h(i25).e();
                i26 = ((e) oxeVar).currentAccount;
                ms0 ms0Var2 = new ms0(i26, (a9c) lgcVar, true, false, (byte) 10);
                ms0Var2.T = 1L;
                ms0Var2.S1 = false;
                arrayList.add(ms0Var2);
            }
            lgc lgcVar2 = new lgc();
            jlb O0 = oxeVar.O1 < 0 ? oxeVar.getMessagesController().O0(Long.valueOf(-oxeVar.O1)) : null;
            if (O0 != null) {
                lgcVar2.message = md6.M0(2131752392, null);
                lgc lgcVar3 = new lgc();
                lgcVar3.message = md6.M0(2131752390, null);
                jlb jlbVar = O0;
                i23 = ((e) oxeVar).currentAccount;
                j = 0;
                ms0 ms0Var3 = new ms0(i23, (a9c) lgcVar3, true, false, (byte) 11);
                qmc qmcVar = new qmc();
                lgcVar2.from_id = qmcVar;
                qmcVar.channel_id = jlbVar.id;
                qmc qmcVar2 = new qmc();
                lgcVar2.peer_id = qmcVar2;
                qmcVar2.channel_id = jlbVar.id;
                ms0Var = ms0Var3;
            } else {
                j = 0;
                if (oxeVar.O1 != 0) {
                    lgcVar2.message = md6.M0(2131753700, null);
                } else if (oxeVar.G1 instanceof b5g) {
                    lgcVar2.message = md6.M0(2131753702, null);
                } else {
                    lgcVar2.message = md6.M0(2131753694, null);
                }
                lgcVar2.from_id = new umc();
                umc umcVar3 = new umc();
                lgcVar2.peer_id = umcVar3;
                i18 = ((e) oxeVar).currentAccount;
                umcVar3.user_id = yhf.h(i18).e();
                ms0Var = null;
            }
            int i28 = currentTimeMillis - 3540;
            lgcVar2.date = i28;
            lgcVar2.dialog_id = 1L;
            lgcVar2.flags = jq7.n4;
            lgcVar2.id = 1;
            lgcVar2.media = new nec();
            lgcVar2.out = false;
            i19 = ((e) oxeVar).currentAccount;
            ms0 ms0Var4 = new ms0(i19, (a9c) lgcVar2, (n57) ms0Var, true, false);
            if (ms0Var != null) {
                ms0Var4.D0 = md6.M0(2131752391, null);
            }
            ms0Var4.T = 1L;
            ms0Var4.S1 = false;
            arrayList.add(ms0Var4);
            if (oxeVar.O1 == j || oxeVar.v0 != null) {
                return;
            }
            w8d b2 = oxeVar.getMessagesController().b2(Long.valueOf(oxeVar.O1));
            lgc lgcVar4 = new lgc();
            lgcVar4.message = "";
            i20 = ((e) oxeVar).currentAccount;
            n57 n57Var = new n57(i20, lgcVar4, true, false);
            n57Var.T = 1L;
            n57Var.U = s92.f;
            arrayList.add(n57Var);
            lgc lgcVar5 = new lgc();
            if (b2 != null) {
                lgcVar5.message = md6.a0(null, null, 2131752167, hif.k(b2, true));
            } else {
                lgcVar5.message = md6.M0(2131752393, null);
            }
            lgcVar5.date = i28;
            lgcVar5.dialog_id = 1L;
            lgcVar5.flags = jq7.n4;
            lgcVar5.from_id = new umc();
            lgcVar5.id = 1;
            lgcVar5.media = new nec();
            lgcVar5.out = false;
            umc umcVar4 = new umc();
            lgcVar5.peer_id = umcVar4;
            i21 = ((e) oxeVar).currentAccount;
            umcVar4.user_id = yhf.h(i21).e();
            i22 = ((e) oxeVar).currentAccount;
            n57 n57Var2 = new n57(i22, lgcVar5, true, false);
            n57Var2.T = 1L;
            n57Var2.S1 = false;
            n57Var2.U = s92.b;
            arrayList.add(n57Var2);
            return;
        }
        if (b == 1) {
            lgc lgcVar6 = new lgc();
            kec kecVar = new kec();
            lgcVar6.media = kecVar;
            kecVar.document = new rsb();
            dsb dsbVar = lgcVar6.media.document;
            dsbVar.mime_type = "audio/mp3";
            dsbVar.file_reference = new byte[0];
            dsbVar.id = -2147483648L;
            dsbVar.size = 2621440L;
            dsbVar.dc_id = TLObject.FLAG_31;
            jsb jsbVar = new jsb();
            jsbVar.file_name = md6.M0(2131747854, null).concat(".mp3");
            lgcVar6.media.document.attributes.add(jsbVar);
            int i29 = currentTimeMillis - 3540;
            lgcVar6.date = i29;
            lgcVar6.dialog_id = 1L;
            lgcVar6.flags = jq7.h4;
            umc umcVar5 = new umc();
            lgcVar6.from_id = umcVar5;
            umcVar5.user_id = yhf.h(yhf.w0).e();
            lgcVar6.id = 1;
            lgcVar6.out = true;
            umc umcVar6 = new umc();
            lgcVar6.peer_id = umcVar6;
            umcVar6.user_id = 0L;
            n57 n57Var3 = new n57(yhf.w0, lgcVar6, true, false);
            boolean z2 = i21.a;
            lgc lgcVar7 = new lgc();
            String M0 = md6.M0(2131747857, null);
            StringBuilder sb = new StringBuilder(M0);
            int indexOf = M0.indexOf(42);
            int lastIndexOf = M0.lastIndexOf(42);
            if (indexOf != -1 && lastIndexOf != -1) {
                sb.replace(lastIndexOf, lastIndexOf + 1, "");
                sb.replace(indexOf, indexOf + 1, "");
                udc udcVar = new udc();
                udcVar.offset = indexOf;
                udcVar.length = (lastIndexOf - indexOf) - 1;
                udcVar.url = "https://telegram.org";
                lgcVar7.entities.add(udcVar);
            }
            lgcVar7.message = sb.toString();
            lgcVar7.date = currentTimeMillis - 2640;
            lgcVar7.dialog_id = 1L;
            lgcVar7.flags = jq7.h4;
            umc umcVar7 = new umc();
            lgcVar7.from_id = umcVar7;
            umcVar7.user_id = yhf.h(yhf.w0).e();
            lgcVar7.id = 1;
            lgcVar7.media = new nec();
            lgcVar7.out = true;
            umc umcVar8 = new umc();
            lgcVar7.peer_id = umcVar8;
            umcVar8.user_id = 0L;
            n57 n57Var4 = new n57(yhf.w0, lgcVar7, true, false);
            n57Var4.S1 = false;
            n57Var4.T = 1L;
            arrayList.add(n57Var4);
            lgc lgcVar8 = new lgc();
            lgcVar8.message = md6.M0(2131747858, null);
            lgcVar8.date = i29;
            lgcVar8.dialog_id = 1L;
            lgcVar8.flags = jq7.n4;
            lgcVar8.from_id = new umc();
            lgcVar8.id = 1;
            bgc bgcVar = new bgc();
            lgcVar8.reply_to = bgcVar;
            bgcVar.flags |= 16;
            bgcVar.reply_to_msg_id = 5;
            lgcVar8.media = new nec();
            lgcVar8.out = false;
            umc umcVar9 = new umc();
            lgcVar8.peer_id = umcVar9;
            umcVar9.user_id = yhf.h(yhf.w0).e();
            n57 n57Var5 = new n57(yhf.w0, lgcVar8, true, false);
            n57Var5.D0 = md6.M0(2131747856, null);
            n57Var4.D0 = "Test User";
            n57Var5.T = 1L;
            n57Var5.S1 = false;
            n57Var5.C = n57Var3;
            n57Var4.C = n57Var5;
            arrayList.add(n57Var5);
            arrayList.add(n57Var3);
            lgc lgcVar9 = new lgc();
            lgcVar9.date = currentTimeMillis - 3480;
            lgcVar9.dialog_id = 1L;
            lgcVar9.flags = jq7.h4;
            lgcVar9.out = false;
            lgcVar9.from_id = new umc();
            lgcVar9.id = 1;
            kec kecVar2 = new kec();
            lgcVar9.media = kecVar2;
            kecVar2.flags |= 3;
            kecVar2.document = new rsb();
            dsb dsbVar2 = lgcVar9.media.document;
            dsbVar2.mime_type = "audio/ogg";
            dsbVar2.file_reference = new byte[0];
            gsb gsbVar = new gsb();
            gsbVar.flags = 1028;
            gsbVar.duration = 3.0d;
            gsbVar.voice = true;
            gsbVar.waveform = new byte[]{0, 4, 17, -50, -93, 86, -103, -45, -12, -26, 63, -25, -3, 109, -114, -54, -4, -1, -1, -1, -1, -29, -1, -1, -25, -1, -1, -97, -43, 57, -57, -108, 1, -91, -4, -47, 21, 99, 10, 97, 43, 45, 115, -112, -77, 51, -63, 66, 40, 34, -122, -116, 48, -124, 16, 66, -120, 16, 68, 16, 33, 4, 1};
            lgcVar9.media.document.attributes.add(gsbVar);
            lgcVar9.out = true;
            umc umcVar10 = new umc();
            lgcVar9.peer_id = umcVar10;
            umcVar10.user_id = 0L;
            i17 = ((e) oxeVar).currentAccount;
            n57 n57Var6 = new n57(i17, lgcVar9, true, false);
            n57Var6.i0 = 1;
            n57Var6.b0 = 0.3f;
            n57Var6.E0 = true;
            arrayList.add(n57Var6);
            return;
        }
        if (z) {
            iad iadVar = new iad();
            iadVar.id = 2147483647L;
            iadVar.first_name = "Me";
            iad iadVar2 = new iad();
            iadVar2.id = 2147483646L;
            iadVar2.first_name = "Serj";
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(iadVar);
            arrayList2.add(iadVar2);
            i13 = ((e) oxeVar).currentAccount;
            rd7.w1(i13).o4(arrayList2, true);
            lgc lgcVar10 = new lgc();
            lgcVar10.message = "Guess why Half-Life 3 was never released.";
            int i30 = currentTimeMillis - 2640;
            lgcVar10.date = i30;
            lgcVar10.dialog_id = -1L;
            lgcVar10.flags = jq7.h4;
            lgcVar10.id = 2147483646;
            lgcVar10.media = new nec();
            lgcVar10.out = false;
            smc smcVar = new smc();
            lgcVar10.peer_id = smcVar;
            smcVar.chat_id = 1L;
            umc umcVar11 = new umc();
            lgcVar10.from_id = umcVar11;
            umcVar11.user_id = iadVar2.id;
            i14 = ((e) oxeVar).currentAccount;
            arrayList.add(new n57(i14, lgcVar10, true, false));
            lgc lgcVar11 = new lgc();
            lgcVar11.message = "No.\nAnd every unnecessary ping of the dev delays the release for 10 days.\nEvery request for ETA delays the release for 2 weeks.";
            lgcVar11.date = i30;
            lgcVar11.dialog_id = -1L;
            lgcVar11.flags = jq7.h4;
            lgcVar11.id = 1;
            lgcVar11.media = new nec();
            lgcVar11.out = false;
            smc smcVar2 = new smc();
            lgcVar11.peer_id = smcVar2;
            smcVar2.chat_id = 1L;
            umc umcVar12 = new umc();
            lgcVar11.from_id = umcVar12;
            umcVar12.user_id = iadVar2.id;
            i15 = ((e) oxeVar).currentAccount;
            arrayList.add(new n57(i15, lgcVar11, true, false));
            lgc lgcVar12 = new lgc();
            lgcVar12.message = "Is source code for Android coming anytime soon?";
            lgcVar12.date = currentTimeMillis - 3000;
            lgcVar12.dialog_id = -1L;
            lgcVar12.flags = jq7.h4;
            lgcVar12.id = 1;
            lgcVar12.media = new nec();
            lgcVar12.out = false;
            smc smcVar3 = new smc();
            lgcVar12.peer_id = smcVar3;
            smcVar3.chat_id = 1L;
            umc umcVar13 = new umc();
            lgcVar12.from_id = umcVar13;
            umcVar13.user_id = iadVar.id;
            i16 = ((e) oxeVar).currentAccount;
            arrayList.add(new n57(i16, lgcVar12, true, false));
            return;
        }
        lgc lgcVar13 = new lgc();
        lgcVar13.message = md6.M0(2131743506, null);
        int i31 = currentTimeMillis - 3540;
        lgcVar13.date = i31;
        lgcVar13.dialog_id = 1L;
        lgcVar13.flags = jq7.h4;
        umc umcVar14 = new umc();
        lgcVar13.from_id = umcVar14;
        i = ((e) oxeVar).currentAccount;
        umcVar14.user_id = yhf.h(i).e();
        lgcVar13.id = 1;
        lgcVar13.media = new nec();
        lgcVar13.out = true;
        umc umcVar15 = new umc();
        lgcVar13.peer_id = umcVar15;
        umcVar15.user_id = 0L;
        i2 = ((e) oxeVar).currentAccount;
        n57 n57Var7 = new n57(i2, lgcVar13, true, false);
        lgc lgcVar14 = new lgc();
        lgcVar14.message = md6.M0(2131743505, null);
        lgcVar14.date = currentTimeMillis - 2640;
        lgcVar14.dialog_id = 1L;
        lgcVar14.flags = jq7.h4;
        umc umcVar16 = new umc();
        lgcVar14.from_id = umcVar16;
        i3 = ((e) oxeVar).currentAccount;
        umcVar16.user_id = yhf.h(i3).e();
        lgcVar14.id = 1;
        lgcVar14.media = new nec();
        lgcVar14.out = true;
        umc umcVar17 = new umc();
        lgcVar14.peer_id = umcVar17;
        umcVar17.user_id = 0L;
        i4 = ((e) oxeVar).currentAccount;
        arrayList.add(new n57(i4, lgcVar14, true, false));
        lgc lgcVar15 = new lgc();
        lgcVar15.date = currentTimeMillis - 3470;
        lgcVar15.dialog_id = 1L;
        lgcVar15.flags = jq7.h4;
        lgcVar15.from_id = new umc();
        lgcVar15.id = 5;
        kec kecVar3 = new kec();
        lgcVar15.media = kecVar3;
        kecVar3.flags |= 3;
        kecVar3.document = new rsb();
        dsb dsbVar3 = lgcVar15.media.document;
        dsbVar3.mime_type = "audio/mp4";
        dsbVar3.file_reference = new byte[0];
        gsb gsbVar2 = new gsb();
        gsbVar2.duration = 243.0d;
        gsbVar2.performer = md6.M0(2131743501, null);
        gsbVar2.title = md6.M0(2131743500, null);
        lgcVar15.media.document.attributes.add(gsbVar2);
        lgcVar15.out = false;
        umc umcVar18 = new umc();
        lgcVar15.peer_id = umcVar18;
        i5 = ((e) oxeVar).currentAccount;
        umcVar18.user_id = yhf.h(i5).e();
        i6 = ((e) oxeVar).currentAccount;
        arrayList.add(new n57(i6, lgcVar15, true, false));
        lgc lgcVar16 = new lgc();
        lgcVar16.message = md6.M0(2131743504, null);
        lgcVar16.date = i31;
        lgcVar16.dialog_id = 1L;
        lgcVar16.flags = jq7.n4;
        lgcVar16.from_id = new umc();
        lgcVar16.id = 1;
        bgc bgcVar2 = new bgc();
        lgcVar16.reply_to = bgcVar2;
        bgcVar2.flags |= 16;
        bgcVar2.reply_to_msg_id = 5;
        lgcVar16.media = new nec();
        lgcVar16.out = false;
        umc umcVar19 = new umc();
        lgcVar16.peer_id = umcVar19;
        i7 = ((e) oxeVar).currentAccount;
        umcVar19.user_id = yhf.h(i7).e();
        i8 = ((e) oxeVar).currentAccount;
        n57 n57Var8 = new n57(i8, lgcVar16, true, false);
        n57Var8.D0 = md6.M0(2131743503, null);
        n57Var8.C = n57Var7;
        arrayList.add(n57Var8);
        lgc lgcVar17 = new lgc();
        lgcVar17.date = currentTimeMillis - 3480;
        lgcVar17.dialog_id = 1L;
        lgcVar17.flags = jq7.h4;
        umc umcVar20 = new umc();
        lgcVar17.from_id = umcVar20;
        i9 = ((e) oxeVar).currentAccount;
        umcVar20.user_id = yhf.h(i9).e();
        lgcVar17.id = 1;
        kec kecVar4 = new kec();
        lgcVar17.media = kecVar4;
        kecVar4.flags |= 3;
        kecVar4.document = new rsb();
        dsb dsbVar4 = lgcVar17.media.document;
        dsbVar4.mime_type = "audio/ogg";
        dsbVar4.file_reference = new byte[0];
        gsb gsbVar3 = new gsb();
        gsbVar3.flags = 1028;
        gsbVar3.duration = 3.0d;
        gsbVar3.voice = true;
        gsbVar3.waveform = new byte[]{0, 4, 17, -50, -93, 86, -103, -45, -12, -26, 63, -25, -3, 109, -114, -54, -4, -1, -1, -1, -1, -29, -1, -1, -25, -1, -1, -97, -43, 57, -57, -108, 1, -91, -4, -47, 21, 99, 10, 97, 43, 45, 115, -112, -77, 51, -63, 66, 40, 34, -122, -116, 48, -124, 16, 66, -120, 16, 68, 16, 33, 4, 1};
        lgcVar17.media.document.attributes.add(gsbVar3);
        lgcVar17.out = true;
        umc umcVar21 = new umc();
        lgcVar17.peer_id = umcVar21;
        umcVar21.user_id = 0L;
        i10 = ((e) oxeVar).currentAccount;
        n57 n57Var9 = new n57(i10, lgcVar17, true, false);
        n57Var9.i0 = 1;
        n57Var9.b0 = 0.3f;
        n57Var9.E0 = true;
        arrayList.add(n57Var9);
        arrayList.add(n57Var7);
        lgc lgcVar18 = new lgc();
        lgcVar18.date = currentTimeMillis - 3590;
        lgcVar18.dialog_id = 1L;
        lgcVar18.flags = jq7.f4;
        lgcVar18.from_id = new umc();
        lgcVar18.id = 1;
        zec zecVar = new zec();
        lgcVar18.media = zecVar;
        zecVar.flags |= 3;
        zecVar.photo = new TLRPC.TL_photo();
        TLRPC.Photo photo = lgcVar18.media.photo;
        photo.file_reference = new byte[0];
        photo.has_stickers = false;
        photo.id = 1L;
        photo.access_hash = 0L;
        photo.date = i27;
        unc uncVar = new unc();
        uncVar.size = 0;
        uncVar.w = 500;
        uncVar.h = jq7.Y4;
        uncVar.type = "s";
        uncVar.location = new TLRPC.TL_fileLocationUnavailable();
        lgcVar18.media.photo.sizes.add(uncVar);
        lgcVar18.message = md6.M0(2131743502, null);
        lgcVar18.out = false;
        umc umcVar22 = new umc();
        lgcVar18.peer_id = umcVar22;
        i11 = ((e) oxeVar).currentAccount;
        umcVar22.user_id = yhf.h(i11).e();
        i12 = ((e) oxeVar).currentAccount;
        n57 n57Var10 = new n57(i12, lgcVar18, true, false);
        n57Var10.E0 = true;
        arrayList.add(n57Var10);
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return false;
    }

    public final boolean E() {
        oxe oxeVar = this.f;
        byte b = oxeVar.b;
        if (oxeVar.E0 == null || b != 1 || oxeVar.n != 3 || oxeVar.w.g == 0) {
            if (oxeVar.D0 == null) {
                return false;
            }
            if (b != 2 && (b != 1 || oxeVar.n != 2)) {
                return false;
            }
        }
        return true;
    }

    @Override // d89
    public final int b() {
        int size = this.d.size();
        return E() ? size + 1 : size;
    }

    @Override // d89
    public final int d(int i) {
        if (E()) {
            if (i == 0) {
                if (this.f.n == 3) {
                    s92 s92Var = s92.a;
                    return 11;
                }
                s92 s92Var2 = s92.a;
                return 10;
            }
            i--;
        }
        if (i >= 0) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                return s92.c((n57) arrayList.get(i)).ordinal();
            }
        }
        s92 s92Var3 = s92.a;
        return 11;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        boolean z;
        boolean z2;
        s92 s92Var = s92.P[z89Var.f];
        if (s92Var == s92.w || s92Var == s92.x) {
            return;
        }
        if (E()) {
            i--;
        }
        ArrayList arrayList = this.d;
        n57 n57Var = (n57) arrayList.get(i);
        View view = z89Var.a;
        boolean z3 = view instanceof nb2;
        oxe oxeVar = this.f;
        if (!z3) {
            if (view instanceof pl1) {
                pl1 pl1Var = (pl1) view;
                pl1Var.setMessageObject(n57Var);
                pl1Var.setAlpha(1.0f);
                oxeVar.f1();
                return;
            }
            return;
        }
        nb2 nb2Var = (nb2) view;
        nb2Var.l6 = false;
        int i2 = i - 1;
        int d = d(i2);
        int i3 = i + 1;
        int d2 = d(i3);
        if (!(n57Var.k.reply_markup instanceof sqc) && d == z89Var.f) {
            n57 n57Var2 = (n57) arrayList.get(i2);
            if (n57Var2.c4() == n57Var.c4() && Math.abs(n57Var2.k.date - n57Var.k.date) <= 300) {
                z = true;
                if (d2 == z89Var.f || i3 >= arrayList.size()) {
                    z2 = false;
                } else {
                    n57 n57Var3 = (n57) arrayList.get(i3);
                    z2 = !(n57Var3.k.reply_markup instanceof sqc) && n57Var3.c4() == n57Var.c4() && Math.abs(n57Var3.k.date - n57Var.k.date) <= 300;
                }
                nb2Var.l6 = !this.e || oxeVar.O1 < 0;
                nb2Var.setFullyDraw(true);
                nb2Var.O3(n57Var, null, z, z2, false);
            }
        }
        z = false;
        if (d2 == z89Var.f) {
        }
        z2 = false;
        nb2Var.l6 = !this.e || oxeVar.O1 < 0;
        nb2Var.setFullyDraw(true);
        nb2Var.O3(n57Var, null, z, z2, false);
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        eg8 eg8Var;
        View view;
        int i2;
        s92 s92Var = s92.P[i];
        s92 s92Var2 = s92.a;
        oxe oxeVar = this.f;
        if (s92Var == s92Var2) {
            i2 = ((e) oxeVar).currentAccount;
            nb2 nb2Var = new nb2(this.c, i2, false, null, new xe(this, (byte) 4));
            nb2Var.setDelegate(new cj2((byte) 29));
            view = nb2Var;
        } else {
            boolean b = s92Var.b();
            Context context = this.c;
            if (b) {
                pl1 y = pl1.y(context, s92Var, false, oxeVar.a);
                y.setDelegate(new fh5((byte) 29));
                view = y;
            } else {
                if (s92Var == s92.w) {
                    if (oxeVar.D0.getParent() != null) {
                        ((ViewGroup) oxeVar.D0.getParent()).removeView(oxeVar.D0);
                    }
                    eg8Var = new eg8(context, (byte) 20);
                    eg8Var.addView(oxeVar.D0, f2i.e(-1, 76, 17));
                } else if (s92Var == s92.f) {
                    view = new m62(oxeVar.getParentActivity(), (byte) 29);
                } else {
                    if (oxeVar.E0.getParent() != null) {
                        ((ViewGroup) oxeVar.E0.getParent()).removeView(oxeVar.E0);
                    }
                    eg8Var = new eg8(context, (byte) 21);
                    eg8Var.addView(oxeVar.E0, f2i.e(-1, 76, 17));
                }
                view = eg8Var;
            }
        }
        return tm6.k(view, view, -1, -2);
    }
}

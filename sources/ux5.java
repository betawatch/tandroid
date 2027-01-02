// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ux5 extends ny0 {
    public static final /* synthetic */ int s1 = 0;
    public int k1;
    public final String l1;
    public final e m1;
    public final hnb n1;
    public final jlb o1;
    public final TextView p1;
    public final RadialProgressView q1;
    public d41 r1;

    /* JADX WARN: Removed duplicated region for block: B:101:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ux5(Context context, TLObject tLObject, String str, e eVar, ave aveVar) {
        super(1, aveVar, context, false);
        String str2;
        final long j;
        long j2;
        hnb hnbVar;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        String str3;
        String str4;
        tt9 tt9Var;
        final boolean z4;
        boolean isEmpty;
        hnb hnbVar2;
        boolean z5;
        String format;
        this.x0 = false;
        this.w0 = false;
        G(eve.X5);
        this.k1 = this.I0;
        this.m1 = eVar;
        if (tLObject instanceof hnb) {
            hnb hnbVar3 = (hnb) tLObject;
            this.n1 = hnbVar3;
            jlb jlbVar = hnbVar3.chat;
            j2 = jlbVar != null ? -jlbVar.id : 0L;
        } else {
            if (!(tLObject instanceof jlb)) {
                str2 = str;
                j = 0;
                this.l1 = str2;
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setClickable(true);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(linearLayout);
                NestedScrollView nestedScrollView = new NestedScrollView(context);
                nestedScrollView.addView(frameLayout);
                this.Q = nestedScrollView;
                ImageView imageView = new ImageView(context);
                imageView.setBackground(eve.d0(eve.u0(eve.c6, this.K0), 1, -1));
                fwe.s(imageView, eve.sj, aveVar, PorterDuff.Mode.SRC_ATOP);
                imageView.setImageResource(R.drawable.ic_layer_close);
                imageView.setOnClickListener(new gz4(this, (byte) 20));
                int M = pm.M(8.0f);
                imageView.setPadding(M, M, M, M);
                frameLayout.addView(imageView, f2i.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                vf0 vf0Var = new vf0(context);
                vf0Var.setRoundRadius(pm.M(45.0f));
                linearLayout.addView(vf0Var, f2i.t(90, 90, 49, 0, 27, 0, 0));
                hnbVar = this.n1;
                if (hnbVar == null) {
                    if (hnbVar.chat != null) {
                        md0 md0Var = new md0(this.n1.chat);
                        hnb hnbVar4 = this.n1;
                        jlb jlbVar2 = hnbVar4.chat;
                        String str5 = jlbVar2.title;
                        i2 = jlbVar2.participants_count;
                        vf0Var.a.S(jlbVar2, md0Var, hnbVar4);
                        vf0Var.g();
                        str4 = str5;
                        i = 20;
                    } else {
                        md0 md0Var2 = new md0((ave) null);
                        i = 20;
                        md0Var2.j(0L, this.n1.title, null, null);
                        hnb hnbVar5 = this.n1;
                        String str6 = hnbVar5.title;
                        i2 = hnbVar5.participants_count;
                        vf0Var.m(vo5.h(sc4.y(hnbVar5.photo.sizes, 50, false, null, false), this.n1.photo), "50_50", md0Var2, this.n1);
                        str4 = str6;
                    }
                    hnb hnbVar6 = this.n1;
                    str3 = hnbVar6.about;
                    z2 = hnbVar6.verified;
                    z3 = hnbVar6.fake;
                    z = hnbVar6.scam;
                } else {
                    i = 20;
                    if (this.o1 != null) {
                        md0 md0Var3 = new md0(this.o1);
                        str4 = this.o1.title;
                        nlb P0 = rd7.w1(this.a).P0(this.o1.id);
                        String str7 = P0 != null ? P0.about : null;
                        i2 = Math.max(this.o1.participants_count, P0 != null ? P0.participants_count : 0);
                        jlb jlbVar3 = this.o1;
                        vf0Var.a.S(jlbVar3, md0Var3, jlbVar3);
                        vf0Var.g();
                        jlb jlbVar4 = this.o1;
                        z2 = jlbVar4.verified;
                        boolean z6 = jlbVar4.fake;
                        z = jlbVar4.scam;
                        String str8 = str7;
                        z3 = z6;
                        str3 = str8;
                    } else {
                        z = false;
                        z2 = false;
                        z3 = false;
                        i2 = 0;
                        str3 = null;
                        str4 = null;
                    }
                }
                nka nkaVar = new nka(context);
                nkaVar.setTypeface(pm.o());
                nkaVar.setTextSize(i);
                int i3 = eve.d5;
                fwe.W(nkaVar, i3, aveVar);
                nkaVar.l(str4, false);
                nkaVar.setGravity(17);
                linearLayout.addView(nkaVar, f2i.t(-2, -2, 49, 10, 10, 10, i2 <= 0 ? 0 : i));
                if (!z) {
                    tt9Var = eve.d1;
                } else {
                    if (!z3) {
                        if (z2) {
                            nkaVar.i(new mm2(eve.c1, eve.g1));
                        }
                        hnb hnbVar7 = this.n1;
                        z4 = (hnbVar7 == null && ((hnbVar7.channel && !hnbVar7.megagroup) || lc2.V(hnbVar7.chat))) || (lc2.T(this.o1) && !this.o1.megagroup);
                        isEmpty = TextUtils.isEmpty(str3);
                        TextView k = s98.k(context, 1, 13.0f);
                        int i4 = eve.l5;
                        fwe.X(k, i4, aveVar);
                        k.setSingleLine(true);
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        k.setEllipsize(truncateAt);
                        k.setText(z4 ? md6.M0(2131752258, null).toLowerCase() : md6.M0(2131748247, null).toLowerCase());
                        linearLayout.addView(k, f2i.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : 20));
                        if (!isEmpty) {
                            TextView textView = new TextView(context);
                            textView.setGravity(17);
                            textView.setText(str3);
                            fwe.X(textView, i3, aveVar);
                            textView.setTextSize(1, 15.0f);
                            linearLayout.addView(textView, f2i.t(-1, -2, 48, 24, 10, 24, 20));
                        }
                        hnbVar2 = this.n1;
                        if (hnbVar2 != null || hnbVar2.request_needed) {
                            FrameLayout frameLayout2 = new FrameLayout(getContext());
                            linearLayout.addView(frameLayout2, f2i.o(-1, -2));
                            RadialProgressView radialProgressView = new RadialProgressView(getContext(), aveVar);
                            this.q1 = radialProgressView;
                            int i5 = eve.xi;
                            radialProgressView.setProgressColorKey(i5);
                            radialProgressView.setSize(pm.M(32.0f));
                            radialProgressView.setVisibility(4);
                            frameLayout2.addView(radialProgressView, f2i.e(48, 48, 17));
                            TextView textView2 = new TextView(getContext());
                            this.p1 = textView2;
                            int M2 = pm.M(24.0f);
                            int u0 = eve.u0(i5, this.K0);
                            int i6 = eve.zi;
                            int u02 = eve.u0(i6, this.K0);
                            km9 h0 = eve.h0(M2, M2, M2, M2, u0, u02, u02);
                            bwe M3 = fwe.M(i5);
                            bwe M4 = fwe.M(i6);
                            textView2.setBackground(h0);
                            fwe.j(textView2, h0, M3, M4, aveVar);
                            textView2.setEllipsize(truncateAt);
                            textView2.setGravity(17);
                            textView2.setSingleLine(true);
                            textView2.setText(md6.M0(z4 ? 2131745703 : 2131745699, null));
                            fwe.X(textView2, eve.Bi, aveVar);
                            textView2.setTextSize(1, 14.0f);
                            textView2.setTypeface(pm.o());
                            textView2.setOnClickListener(new View.OnClickListener() { // from class: rx5
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final ux5 ux5Var = ux5.this;
                                    jlb jlbVar5 = ux5Var.o1;
                                    final byte b = 0;
                                    pm.i3(new Runnable() { // from class: sx5
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b2 = b;
                                            ux5 ux5Var2 = ux5Var;
                                            switch (b2) {
                                                case 0:
                                                    if (!ux5Var2.L) {
                                                        ux5Var2.p1.setVisibility(4);
                                                        ux5Var2.q1.setVisibility(0);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    ux5Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    hnb hnbVar8 = ux5Var.n1;
                                    boolean z7 = z4;
                                    if (hnbVar8 != null || jlbVar5 == null) {
                                        zce zceVar = new zce();
                                        zceVar.hash = ux5Var.l1;
                                        ConnectionsManager.getInstance(ux5Var.a).sendRequest(zceVar, new x87(ux5Var, j, z7, zceVar), 2);
                                    } else {
                                        final byte b2 = 1;
                                        rd7.w1(ux5Var.a).k(jlbVar5.id, yhf.h(ux5Var.a).f(), null, null, true, new Runnable() { // from class: sx5
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b22 = b2;
                                                ux5 ux5Var2 = ux5Var;
                                                switch (b22) {
                                                    case 0:
                                                        if (!ux5Var2.L) {
                                                            ux5Var2.p1.setVisibility(4);
                                                            ux5Var2.q1.setVisibility(0);
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        ux5Var2.dismiss();
                                                        break;
                                                }
                                            }
                                        }, new s51(ux5Var, z7, (byte) 8));
                                    }
                                }
                            });
                            frameLayout2.addView(textView2, f2i.t(-1, 48, 8388611, 14, 0, 14, 0));
                            TextView textView3 = new TextView(getContext());
                            textView3.setGravity(17);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setText(md6.M0(z4 ? 2131745701 : 2131745697, null));
                            fwe.X(textView3, i4, aveVar);
                            linearLayout.addView(textView3, f2i.t(-1, -2, 48, 24, 17, 24, 15));
                        }
                        byte b = 3;
                        if (hnbVar2.participants.isEmpty()) {
                            z5 = false;
                        } else {
                            int min = Math.min(this.n1.participants.size(), 3);
                            ce0 ce0Var = new ce0(context, false);
                            ce0Var.setAvatarsTextSize(pm.M(20.0f));
                            ce0Var.setSize(pm.M(38.0f));
                            ce0Var.setCount(min);
                            ce0Var.setStepFactor(0.65f);
                            for (int i7 = 0; i7 < min; i7++) {
                                ce0Var.b(i7, yhf.w0, this.n1.participants.get(i7));
                            }
                            ce0Var.a(false);
                            linearLayout.addView(ce0Var, f2i.t((int) (((min - 1) * 25.699999f) + 38.0f), 44, 17, 0, 2, 0, 4));
                            TextView textView4 = new TextView(context);
                            textView4.setTextSize(1, 13.0f);
                            fwe.X(textView4, eve.l5, aveVar);
                            textView4.setGravity(17);
                            if (min == 1) {
                                z5 = false;
                                format = z0(textView4, this.n1, 0).toString();
                            } else {
                                z5 = false;
                                if (min == 2) {
                                    format = md6.a0("RequestToJoinMembersTwo", null, 2131745691, z0(textView4, this.n1, 0), z0(textView4, this.n1, 1));
                                } else if (i2 == 3) {
                                    format = md6.a0("RequestToJoinMembersThree", null, 2131745692, z0(textView4, this.n1, 0), z0(textView4, this.n1, 1), z0(textView4, this.n1, 2));
                                    z5 = false;
                                } else {
                                    int max = Math.max(i2 - min, 2);
                                    z5 = false;
                                    format = String.format(md6.J0(max, "RequestToJoinMembersAll"), z0(textView4, this.n1, 0), z0(textView4, this.n1, 1), Integer.valueOf(max));
                                }
                            }
                            textView4.setText(format);
                            linearLayout.addView(textView4, f2i.t(-2, -2, 49, 10, 0, 10, 24));
                        }
                        hnb hnbVar8 = this.n1;
                        if ((hnbVar8.channel && !hnbVar8.megagroup) || (lc2.T(hnbVar8.chat) && !this.n1.chat.megagroup)) {
                            z5 = true;
                        }
                        TextView textView5 = new TextView(getContext());
                        int M5 = pm.M(24.0f);
                        int i8 = eve.xi;
                        int u03 = eve.u0(i8, this.K0);
                        int i9 = eve.zi;
                        int u04 = eve.u0(i9, this.K0);
                        km9 h02 = eve.h0(M5, M5, M5, M5, u03, u04, u04);
                        bwe M6 = fwe.M(i8);
                        bwe M7 = fwe.M(i9);
                        textView5.setBackground(h02);
                        fwe.j(textView5, h02, M6, M7, aveVar);
                        bai.b(textView5, 0.02f, 1.2f);
                        textView5.setEllipsize(TextUtils.TruncateAt.END);
                        textView5.setGravity(17);
                        textView5.setSingleLine(true);
                        textView5.setText(md6.M0(z5 ? 2131746193 : 2131746192, null));
                        vd4.x(textView5, eve.Bi, aveVar, 1, 14.0f);
                        linearLayout.addView(textView5, f2i.t(-1, 48, 8388611, 14, 0, 14, 14));
                        textView5.setOnClickListener(new g00(this, j, b));
                        return;
                    }
                    tt9Var = eve.e1;
                }
                nkaVar.i(tt9Var);
                hnb hnbVar72 = this.n1;
                if (hnbVar72 == null) {
                }
                isEmpty = TextUtils.isEmpty(str3);
                TextView k2 = s98.k(context, 1, 13.0f);
                int i42 = eve.l5;
                fwe.X(k2, i42, aveVar);
                k2.setSingleLine(true);
                TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                k2.setEllipsize(truncateAt2);
                k2.setText(z4 ? md6.M0(2131752258, null).toLowerCase() : md6.M0(2131748247, null).toLowerCase());
                linearLayout.addView(k2, f2i.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : 20));
                if (!isEmpty) {
                }
                hnbVar2 = this.n1;
                if (hnbVar2 != null) {
                }
                FrameLayout frameLayout22 = new FrameLayout(getContext());
                linearLayout.addView(frameLayout22, f2i.o(-1, -2));
                RadialProgressView radialProgressView2 = new RadialProgressView(getContext(), aveVar);
                this.q1 = radialProgressView2;
                int i52 = eve.xi;
                radialProgressView2.setProgressColorKey(i52);
                radialProgressView2.setSize(pm.M(32.0f));
                radialProgressView2.setVisibility(4);
                frameLayout22.addView(radialProgressView2, f2i.e(48, 48, 17));
                TextView textView22 = new TextView(getContext());
                this.p1 = textView22;
                int M22 = pm.M(24.0f);
                int u05 = eve.u0(i52, this.K0);
                int i62 = eve.zi;
                int u022 = eve.u0(i62, this.K0);
                km9 h03 = eve.h0(M22, M22, M22, M22, u05, u022, u022);
                bwe M32 = fwe.M(i52);
                bwe M42 = fwe.M(i62);
                textView22.setBackground(h03);
                fwe.j(textView22, h03, M32, M42, aveVar);
                textView22.setEllipsize(truncateAt2);
                textView22.setGravity(17);
                textView22.setSingleLine(true);
                textView22.setText(md6.M0(z4 ? 2131745703 : 2131745699, null));
                fwe.X(textView22, eve.Bi, aveVar);
                textView22.setTextSize(1, 14.0f);
                textView22.setTypeface(pm.o());
                textView22.setOnClickListener(new View.OnClickListener() { // from class: rx5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        final ux5 ux5Var = ux5.this;
                        jlb jlbVar5 = ux5Var.o1;
                        final byte b2 = 0;
                        pm.i3(new Runnable() { // from class: sx5
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                ux5 ux5Var2 = ux5Var;
                                switch (b22) {
                                    case 0:
                                        if (!ux5Var2.L) {
                                            ux5Var2.p1.setVisibility(4);
                                            ux5Var2.q1.setVisibility(0);
                                            break;
                                        }
                                        break;
                                    default:
                                        ux5Var2.dismiss();
                                        break;
                                }
                            }
                        }, 400L);
                        hnb hnbVar82 = ux5Var.n1;
                        boolean z7 = z4;
                        if (hnbVar82 != null || jlbVar5 == null) {
                            zce zceVar = new zce();
                            zceVar.hash = ux5Var.l1;
                            ConnectionsManager.getInstance(ux5Var.a).sendRequest(zceVar, new x87(ux5Var, j, z7, zceVar), 2);
                        } else {
                            final byte b22 = 1;
                            rd7.w1(ux5Var.a).k(jlbVar5.id, yhf.h(ux5Var.a).f(), null, null, true, new Runnable() { // from class: sx5
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b222 = b22;
                                    ux5 ux5Var2 = ux5Var;
                                    switch (b222) {
                                        case 0:
                                            if (!ux5Var2.L) {
                                                ux5Var2.p1.setVisibility(4);
                                                ux5Var2.q1.setVisibility(0);
                                                break;
                                            }
                                            break;
                                        default:
                                            ux5Var2.dismiss();
                                            break;
                                    }
                                }
                            }, new s51(ux5Var, z7, (byte) 8));
                        }
                    }
                });
                frameLayout22.addView(textView22, f2i.t(-1, 48, 8388611, 14, 0, 14, 0));
                TextView textView32 = new TextView(getContext());
                textView32.setGravity(17);
                textView32.setTextSize(1, 14.0f);
                textView32.setText(md6.M0(z4 ? 2131745701 : 2131745697, null));
                fwe.X(textView32, i42, aveVar);
                linearLayout.addView(textView32, f2i.t(-1, -2, 48, 24, 17, 24, 15));
            }
            jlb jlbVar5 = (jlb) tLObject;
            this.o1 = jlbVar5;
            j2 = jlbVar5.id;
        }
        str2 = str;
        j = j2;
        this.l1 = str2;
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setClickable(true);
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout3.addView(linearLayout2);
        NestedScrollView nestedScrollView2 = new NestedScrollView(context);
        nestedScrollView2.addView(frameLayout3);
        this.Q = nestedScrollView2;
        ImageView imageView2 = new ImageView(context);
        imageView2.setBackground(eve.d0(eve.u0(eve.c6, this.K0), 1, -1));
        fwe.s(imageView2, eve.sj, aveVar, PorterDuff.Mode.SRC_ATOP);
        imageView2.setImageResource(R.drawable.ic_layer_close);
        imageView2.setOnClickListener(new gz4(this, (byte) 20));
        int M8 = pm.M(8.0f);
        imageView2.setPadding(M8, M8, M8, M8);
        frameLayout3.addView(imageView2, f2i.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        vf0 vf0Var2 = new vf0(context);
        vf0Var2.setRoundRadius(pm.M(45.0f));
        linearLayout2.addView(vf0Var2, f2i.t(90, 90, 49, 0, 27, 0, 0));
        hnbVar = this.n1;
        if (hnbVar == null) {
        }
        nka nkaVar2 = new nka(context);
        nkaVar2.setTypeface(pm.o());
        nkaVar2.setTextSize(i);
        int i32 = eve.d5;
        fwe.W(nkaVar2, i32, aveVar);
        nkaVar2.l(str4, false);
        nkaVar2.setGravity(17);
        linearLayout2.addView(nkaVar2, f2i.t(-2, -2, 49, 10, 10, 10, i2 <= 0 ? 0 : i));
        if (!z) {
        }
        nkaVar2.i(tt9Var);
        hnb hnbVar722 = this.n1;
        if (hnbVar722 == null) {
        }
        isEmpty = TextUtils.isEmpty(str3);
        TextView k22 = s98.k(context, 1, 13.0f);
        int i422 = eve.l5;
        fwe.X(k22, i422, aveVar);
        k22.setSingleLine(true);
        TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
        k22.setEllipsize(truncateAt22);
        k22.setText(z4 ? md6.M0(2131752258, null).toLowerCase() : md6.M0(2131748247, null).toLowerCase());
        linearLayout2.addView(k22, f2i.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : 20));
        if (!isEmpty) {
        }
        hnbVar2 = this.n1;
        if (hnbVar2 != null) {
        }
        FrameLayout frameLayout222 = new FrameLayout(getContext());
        linearLayout2.addView(frameLayout222, f2i.o(-1, -2));
        RadialProgressView radialProgressView22 = new RadialProgressView(getContext(), aveVar);
        this.q1 = radialProgressView22;
        int i522 = eve.xi;
        radialProgressView22.setProgressColorKey(i522);
        radialProgressView22.setSize(pm.M(32.0f));
        radialProgressView22.setVisibility(4);
        frameLayout222.addView(radialProgressView22, f2i.e(48, 48, 17));
        TextView textView222 = new TextView(getContext());
        this.p1 = textView222;
        int M222 = pm.M(24.0f);
        int u052 = eve.u0(i522, this.K0);
        int i622 = eve.zi;
        int u0222 = eve.u0(i622, this.K0);
        km9 h032 = eve.h0(M222, M222, M222, M222, u052, u0222, u0222);
        bwe M322 = fwe.M(i522);
        bwe M422 = fwe.M(i622);
        textView222.setBackground(h032);
        fwe.j(textView222, h032, M322, M422, aveVar);
        textView222.setEllipsize(truncateAt22);
        textView222.setGravity(17);
        textView222.setSingleLine(true);
        textView222.setText(md6.M0(z4 ? 2131745703 : 2131745699, null));
        fwe.X(textView222, eve.Bi, aveVar);
        textView222.setTextSize(1, 14.0f);
        textView222.setTypeface(pm.o());
        textView222.setOnClickListener(new View.OnClickListener() { // from class: rx5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final ux5 ux5Var = ux5.this;
                jlb jlbVar52 = ux5Var.o1;
                final byte b2 = 0;
                pm.i3(new Runnable() { // from class: sx5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b222 = b2;
                        ux5 ux5Var2 = ux5Var;
                        switch (b222) {
                            case 0:
                                if (!ux5Var2.L) {
                                    ux5Var2.p1.setVisibility(4);
                                    ux5Var2.q1.setVisibility(0);
                                    break;
                                }
                                break;
                            default:
                                ux5Var2.dismiss();
                                break;
                        }
                    }
                }, 400L);
                hnb hnbVar82 = ux5Var.n1;
                boolean z7 = z4;
                if (hnbVar82 != null || jlbVar52 == null) {
                    zce zceVar = new zce();
                    zceVar.hash = ux5Var.l1;
                    ConnectionsManager.getInstance(ux5Var.a).sendRequest(zceVar, new x87(ux5Var, j, z7, zceVar), 2);
                } else {
                    final byte b22 = 1;
                    rd7.w1(ux5Var.a).k(jlbVar52.id, yhf.h(ux5Var.a).f(), null, null, true, new Runnable() { // from class: sx5
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b222 = b22;
                            ux5 ux5Var2 = ux5Var;
                            switch (b222) {
                                case 0:
                                    if (!ux5Var2.L) {
                                        ux5Var2.p1.setVisibility(4);
                                        ux5Var2.q1.setVisibility(0);
                                        break;
                                    }
                                    break;
                                default:
                                    ux5Var2.dismiss();
                                    break;
                            }
                        }
                    }, new s51(ux5Var, z7, (byte) 8));
                }
            }
        });
        frameLayout222.addView(textView222, f2i.t(-1, 48, 8388611, 14, 0, 14, 0));
        TextView textView322 = new TextView(getContext());
        textView322.setGravity(17);
        textView322.setTextSize(1, 14.0f);
        textView322.setText(md6.M0(z4 ? 2131745701 : 2131745697, null));
        fwe.X(textView322, i422, aveVar);
        linearLayout2.addView(textView322, f2i.t(-1, -2, 48, 24, 17, 24, 15));
    }

    public static void A0(Context context, e eVar, d41 d41Var, boolean z) {
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (d41Var == null) {
            d41Var = d41.b0(eVar);
        }
        t31 t31Var = new t31(context, eVar.getResourceProvider());
        t31Var.a.f(R.raw.timer_3, 28, 28, null);
        t31Var.b.setText(md6.M0(2131745690, null));
        t31Var.c.setText(z ? md6.M0(2131745700, null) : md6.M0(2131745696, null));
        d41Var.b(t31Var, 2750).j();
    }

    public static CharSequence z0(TextView textView, hnb hnbVar, int i) {
        String str = hnbVar.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), pm.M(120.0f), TextUtils.TruncateAt.END);
    }

    @Override // ny0
    public final void m0() {
        int u0;
        super.m0();
        try {
            if (this.I0 != this.k1 || (u0 = eve.u0(eve.X5, this.K0)) == this.I0) {
                return;
            }
            E(u0);
            this.k1 = this.I0;
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}

// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_displayStarGift;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qab implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ meb b;

    public /* synthetic */ qab(meb mebVar, byte b) {
        this.a = b;
        this.b = mebVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x020e, code lost:
    
        if (r2 != null) goto L117;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0220  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        boolean z;
        TL_stars.TL_starGiftUnique A1;
        long j;
        boolean z2;
        boolean z3;
        boolean z4;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        TLRPC.Message message;
        byte b = this.a;
        byte b2 = 29;
        byte b3 = 0;
        final meb mebVar = this.b;
        switch (b) {
            case 0:
                mebVar.f2();
                break;
            case 1:
                mebVar.onBackPressed();
                break;
            case 2:
                mebVar.X1();
                break;
            case 3:
                mebVar.M1(mebVar.z1());
                break;
            case 4:
                if (!mebVar.e1()) {
                    mebVar.w2();
                    break;
                } else {
                    mebVar.y2();
                    break;
                }
            case 5:
                mebVar.onBackPressed();
                break;
            case 6:
                mebVar.R1();
                break;
            case 7:
                ydb ydbVar = mebVar.M2;
                ydbVar.h.e();
                ydbVar.i.e();
                ydbVar.j.e();
                ydbVar.k.e();
                break;
            case 8:
                sdd sddVar = mebVar.i3;
                if (sddVar != null) {
                    mebVar.dismiss();
                    cn.h3(new fka(sddVar, (byte) 29), 250L);
                    break;
                }
                break;
            case 9:
                mebVar.f2();
                break;
            case 10:
                mebVar.R1();
                break;
            case 11:
                if (mebVar.A1() != null && mebVar.A1().host_id != null) {
                    mebVar.S1();
                    break;
                } else {
                    ax2.v(null, 2131749699, mebVar.j(), R.raw.info, 36);
                    break;
                }
            case 12:
                mebVar.Z2 = true;
                mebVar.E2(false);
                break;
            case 13:
                mebVar.Z2 = true;
                mebVar.E2(false);
                break;
            case 14:
                mebVar.k1();
                break;
            case 15:
                vj9 x = mebVar.Z1.d[0].getImageReceiver().x();
                if (x != null && !x.m0) {
                    x.J(0, false, false);
                    x.D(false);
                    break;
                }
                break;
            case 16:
                mebVar.onBackPressed();
                break;
            case 17:
                mebVar.onBackPressed();
                break;
            case 18:
                mebVar.M1(mebVar.z1());
                break;
            case 19:
                mebVar.d2();
                break;
            case 20:
                mebVar.onBackPressed();
                break;
            case 21:
                mebVar.dismiss();
                break;
            case 22:
                mebVar.T1(true);
                break;
            case 23:
                mebVar.d2();
                break;
            case 24:
                if (view.getAlpha() >= 1.0f) {
                    f81 f81Var = mebVar.e2;
                    f81Var.i(xo6.M0(2131749654, null), true, true);
                    f81Var.g(null, true);
                    f81Var.setOnClickListener(new ecb(mebVar, (byte) 8));
                    mebVar.Z1.i(3, xo6.M0(2131749646, null), xo6.M0(2131749647, null), null);
                    mebVar.D2(3, true, null);
                    break;
                }
                break;
            case 25:
                if (!mebVar.e2.U && mebVar.g1()) {
                    g85 g85Var = mebVar.h2;
                    if (g85Var == null || !g85Var.isShowing()) {
                        if (z98.p(mebVar.A1()) && !pq7.v1(mebVar.a).r4.B0.f) {
                            mebVar.M1(mebVar.z1());
                            break;
                        } else {
                            e85 e85Var = new e85();
                            e85Var.a = xo6.M0(2131749614, null);
                            e85Var.e = new gcb(mebVar, r1, b3);
                            Context context = mebVar.getContext();
                            int i = mebVar.a;
                            g85 g85Var2 = new g85(context, i, false, km0.a(i).b(), null, e85Var, mebVar.K0);
                            g85[] g85VarArr = {g85Var2};
                            mebVar.h2 = g85Var2;
                            g85Var2.show();
                            break;
                        }
                    }
                }
                break;
            case 26:
                if (!mebVar.e2.U) {
                    mebVar.t2.a(!r0.a.q, true);
                    break;
                }
                break;
            case 27:
                final TL_stars.TL_starGiftUnique A12 = mebVar.A1();
                if (A12 != null && !TextUtils.isEmpty(A12.slug)) {
                    final boolean z5 = A12.host_id == null;
                    if (mebVar.A3 == null) {
                        mebVar.A3 = Boolean.valueOf(!z5);
                    }
                    mebVar.r2(A12, z5);
                    final int i2 = mebVar.z3 + 1;
                    mebVar.z3 = i2;
                    TLMethod_payments_displayStarGift tLMethod_payments_displayStarGift = new TLMethod_payments_displayStarGift();
                    tLMethod_payments_displayStarGift.peer = z5 ? pq7.v1(mebVar.a).m1(hwc.h(mebVar.a).e()) : null;
                    tLMethod_payments_displayStarGift.slug = A12.slug;
                    ConnectionsManager.getInstance(mebVar.a).sendRequestTyped(tLMethod_payments_displayStarGift, new oc((byte) 0), new dyc() { // from class: xab
                        @Override // dyc
                        public final void a(Object obj, Object obj2) {
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            boolean z6 = ((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue;
                            meb mebVar2 = meb.this;
                            if (z6) {
                                mebVar2.A3 = Boolean.valueOf(z5);
                                return;
                            }
                            if (i2 != mebVar2.z3) {
                                return;
                            }
                            mebVar2.r2(A12, mebVar2.A3.booleanValue());
                            mebVar2.j().f0(tL_error != null ? tL_error.text : "NULL_ERROR", false);
                        }
                    });
                    break;
                }
                break;
            case 28:
                String u1 = mebVar.u1();
                TL_stars.TL_starGiftUnique A13 = mebVar.A1();
                xcb xcbVar = mebVar.S1;
                xcbVar.getLocationInWindow(new int[2]);
                g76 I = g76.I(xcbVar, mebVar.K0, view);
                boolean z6 = (mebVar.A1() == null || !meb.G1(mebVar.a, km3.n(mebVar.A1().owner_id)) || !(mebVar.D2 instanceof pgb) || mebVar.C2 == null || mebVar.t1() == null) ? false : true;
                TL_stars.SavedStarGift savedStarGift = mebVar.C2;
                I.l((savedStarGift == null || !savedStarGift.pinned_to_top) ? R.drawable.msg_pin : R.drawable.msg_unpin, xo6.M0((savedStarGift == null || !savedStarGift.pinned_to_top) ? 2131749956 : 2131749751, null), new tab(mebVar, (byte) 17), z6);
                I.l(R.drawable.outline_craft, xo6.M0(2131749668, null), new tab(mebVar, (byte) 24), mebVar.c1());
                I.l(R.drawable.menu_edit_price, xo6.M0(2131750143, null), new tab(mebVar, (byte) 25), (mebVar.A1() == null || !meb.G1(mebVar.a, km3.n(mebVar.A1().owner_id)) || mebVar.A1().resell_amount == null || z98.B(mebVar.A1())) ? false : true);
                I.l(R.drawable.msg_link, xo6.M0(2131751685, null), new obb(mebVar, u1, (byte) 5), u1 != null);
                I.l(R.drawable.msg_share, xo6.M0(2131745012, null), new tab(mebVar, (byte) 26), u1 != null);
                I.l(R.drawable.input_suggest_paid_24, xo6.M0(2131749532, null), new tab(mebVar, (byte) 27), mebVar.e1());
                if (mebVar.j3 == null) {
                    HashMap hashMap = g98.a;
                    if (A13 != null && TextUtils.isEmpty(A13.owner_address) && A13.offer_min_stars > 0 && A13.owner_id != null) {
                        z = true;
                        I.l(R.drawable.input_suggest_paid_24, xo6.M0(2131749532, null), new tab(mebVar, (byte) 28), z);
                        A1 = mebVar.A1();
                        if (A1 == null && A1.theme_available) {
                            long n = km3.n(A1.owner_id);
                            j = 0;
                            long n2 = km3.n(A1.host_id);
                            if ((n > 0 && meb.G1(mebVar.a, n)) || (n2 > 0 && meb.G1(mebVar.a, n2))) {
                                z2 = true;
                                I.l(R.drawable.msg_colors, xo6.M0(2131749264, null), new tab(mebVar, b2), z2);
                                boolean z7 = mebVar.g3 != null && mebVar.B2 && mebVar.C2 != null && meb.F1(mebVar.a, mebVar.R1);
                                TL_stars.SavedStarGift savedStarGift2 = mebVar.C2;
                                I.l((savedStarGift2 != null || savedStarGift2.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, xo6.M0((savedStarGift2 != null || savedStarGift2.unsaved) ? 2131749847 : 2131750067, null), new tab(mebVar, (byte) 13), z7);
                                if (mebVar.g3 == null) {
                                    if (mebVar.t1() != null) {
                                        fi7 fi7Var = mebVar.E2;
                                        if (fi7Var != null && (message = fi7Var.k) != null) {
                                            TLRPC.MessageAction messageAction = message.action;
                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                                                if ((tL_messageActionStarGiftUnique.flags & 16) != 0) {
                                                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                                                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                                                        z4 = meb.G1(mebVar.a, km3.n(tL_starGiftUnique.owner_id));
                                                        if (z4 && !z98.p(A13)) {
                                                            z3 = true;
                                                            I.l(R.drawable.menu_transfer, xo6.M0(2131749785, null), new fcb(mebVar, b3), z3);
                                                            I.l(R.drawable.menu_transfer, xo6.M0(2131749785, null), new tab(mebVar, (byte) 18), mebVar.g3 == null || (mebVar.j3 == null && (mebVar.B2(A13) || mebVar.H1(A13))));
                                                            I.l(R.drawable.menu_feature_paid, xo6.M0(2131749383, null), new tab(mebVar, (byte) 19), (mebVar.f1() || z98.p(A13)) ? false : true);
                                                            I.l(R.drawable.menu_edit_price, xo6.M0(2131750143, null), new tab(mebVar, (byte) 20), !mebVar.f1() && z98.p(A13));
                                                            I.l(R.drawable.msg_delete, xo6.M0(2131750313, null), new tab(mebVar, (byte) 21), !mebVar.f1() && z98.p(A13));
                                                            I.l(R.drawable.msg_view_file, xo6.M0(2131749713, null), new tab(mebVar, (byte) 22), (mebVar.C2 == null || mebVar.p1() == j) ? false : true);
                                                            I.m(R.drawable.msg_delete, new tab(mebVar, (byte) 23), xo6.M0(2131750097, null), mebVar.d1(), true);
                                                            I.t = false;
                                                            I.q0 = true;
                                                            I.s = (short) 0;
                                                            I.d0(r8[0] + mebVar.v0, -cn.M(2.0f));
                                                            mebVar.x0(view, I, false);
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        TL_stars.SavedStarGift savedStarGift3 = mebVar.C2;
                                        if (savedStarGift3 != null) {
                                            TL_stars.StarGift starGift2 = savedStarGift3.gift;
                                            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                                tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                                                z4 = meb.G1(mebVar.a, km3.n(tL_starGiftUnique.owner_id));
                                                if (z4) {
                                                    z3 = true;
                                                    I.l(R.drawable.menu_transfer, xo6.M0(2131749785, null), new fcb(mebVar, b3), z3);
                                                    I.l(R.drawable.menu_transfer, xo6.M0(2131749785, null), new tab(mebVar, (byte) 18), mebVar.g3 == null || (mebVar.j3 == null && (mebVar.B2(A13) || mebVar.H1(A13))));
                                                    I.l(R.drawable.menu_feature_paid, xo6.M0(2131749383, null), new tab(mebVar, (byte) 19), (mebVar.f1() || z98.p(A13)) ? false : true);
                                                    I.l(R.drawable.menu_edit_price, xo6.M0(2131750143, null), new tab(mebVar, (byte) 20), !mebVar.f1() && z98.p(A13));
                                                    I.l(R.drawable.msg_delete, xo6.M0(2131750313, null), new tab(mebVar, (byte) 21), !mebVar.f1() && z98.p(A13));
                                                    I.l(R.drawable.msg_view_file, xo6.M0(2131749713, null), new tab(mebVar, (byte) 22), (mebVar.C2 == null || mebVar.p1() == j) ? false : true);
                                                    I.m(R.drawable.msg_delete, new tab(mebVar, (byte) 23), xo6.M0(2131750097, null), mebVar.d1(), true);
                                                    I.t = false;
                                                    I.q0 = true;
                                                    I.s = (short) 0;
                                                    I.d0(r8[0] + mebVar.v0, -cn.M(2.0f));
                                                    mebVar.x0(view, I, false);
                                                }
                                            }
                                        }
                                        tL_starGiftUnique = mebVar.G2;
                                        break;
                                    }
                                    z4 = false;
                                    if (z4) {
                                    }
                                }
                                z3 = false;
                                I.l(R.drawable.menu_transfer, xo6.M0(2131749785, null), new fcb(mebVar, b3), z3);
                                I.l(R.drawable.menu_transfer, xo6.M0(2131749785, null), new tab(mebVar, (byte) 18), mebVar.g3 == null || (mebVar.j3 == null && (mebVar.B2(A13) || mebVar.H1(A13))));
                                I.l(R.drawable.menu_feature_paid, xo6.M0(2131749383, null), new tab(mebVar, (byte) 19), (mebVar.f1() || z98.p(A13)) ? false : true);
                                I.l(R.drawable.menu_edit_price, xo6.M0(2131750143, null), new tab(mebVar, (byte) 20), !mebVar.f1() && z98.p(A13));
                                I.l(R.drawable.msg_delete, xo6.M0(2131750313, null), new tab(mebVar, (byte) 21), !mebVar.f1() && z98.p(A13));
                                I.l(R.drawable.msg_view_file, xo6.M0(2131749713, null), new tab(mebVar, (byte) 22), (mebVar.C2 == null || mebVar.p1() == j) ? false : true);
                                I.m(R.drawable.msg_delete, new tab(mebVar, (byte) 23), xo6.M0(2131750097, null), mebVar.d1(), true);
                                I.t = false;
                                I.q0 = true;
                                I.s = (short) 0;
                                I.d0(r8[0] + mebVar.v0, -cn.M(2.0f));
                                mebVar.x0(view, I, false);
                            }
                        } else {
                            j = 0;
                        }
                        z2 = false;
                        I.l(R.drawable.msg_colors, xo6.M0(2131749264, null), new tab(mebVar, b2), z2);
                        if (mebVar.g3 != null) {
                        }
                        TL_stars.SavedStarGift savedStarGift22 = mebVar.C2;
                        I.l((savedStarGift22 != null || savedStarGift22.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, xo6.M0((savedStarGift22 != null || savedStarGift22.unsaved) ? 2131749847 : 2131750067, null), new tab(mebVar, (byte) 13), z7);
                        if (mebVar.g3 == null) {
                        }
                        z3 = false;
                        I.l(R.drawable.menu_transfer, xo6.M0(2131749785, null), new fcb(mebVar, b3), z3);
                        I.l(R.drawable.menu_transfer, xo6.M0(2131749785, null), new tab(mebVar, (byte) 18), mebVar.g3 == null || (mebVar.j3 == null && (mebVar.B2(A13) || mebVar.H1(A13))));
                        I.l(R.drawable.menu_feature_paid, xo6.M0(2131749383, null), new tab(mebVar, (byte) 19), (mebVar.f1() || z98.p(A13)) ? false : true);
                        I.l(R.drawable.menu_edit_price, xo6.M0(2131750143, null), new tab(mebVar, (byte) 20), !mebVar.f1() && z98.p(A13));
                        I.l(R.drawable.msg_delete, xo6.M0(2131750313, null), new tab(mebVar, (byte) 21), !mebVar.f1() && z98.p(A13));
                        I.l(R.drawable.msg_view_file, xo6.M0(2131749713, null), new tab(mebVar, (byte) 22), (mebVar.C2 == null || mebVar.p1() == j) ? false : true);
                        I.m(R.drawable.msg_delete, new tab(mebVar, (byte) 23), xo6.M0(2131750097, null), mebVar.d1(), true);
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        I.d0(r8[0] + mebVar.v0, -cn.M(2.0f));
                        mebVar.x0(view, I, false);
                    }
                }
                z = false;
                I.l(R.drawable.input_suggest_paid_24, xo6.M0(2131749532, null), new tab(mebVar, (byte) 28), z);
                A1 = mebVar.A1();
                if (A1 == null) {
                }
                j = 0;
                z2 = false;
                I.l(R.drawable.msg_colors, xo6.M0(2131749264, null), new tab(mebVar, b2), z2);
                if (mebVar.g3 != null) {
                }
                TL_stars.SavedStarGift savedStarGift222 = mebVar.C2;
                I.l((savedStarGift222 != null || savedStarGift222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, xo6.M0((savedStarGift222 != null || savedStarGift222.unsaved) ? 2131749847 : 2131750067, null), new tab(mebVar, (byte) 13), z7);
                if (mebVar.g3 == null) {
                }
                z3 = false;
                I.l(R.drawable.menu_transfer, xo6.M0(2131749785, null), new fcb(mebVar, b3), z3);
                I.l(R.drawable.menu_transfer, xo6.M0(2131749785, null), new tab(mebVar, (byte) 18), mebVar.g3 == null || (mebVar.j3 == null && (mebVar.B2(A13) || mebVar.H1(A13))));
                I.l(R.drawable.menu_feature_paid, xo6.M0(2131749383, null), new tab(mebVar, (byte) 19), (mebVar.f1() || z98.p(A13)) ? false : true);
                I.l(R.drawable.menu_edit_price, xo6.M0(2131750143, null), new tab(mebVar, (byte) 20), !mebVar.f1() && z98.p(A13));
                I.l(R.drawable.msg_delete, xo6.M0(2131750313, null), new tab(mebVar, (byte) 21), !mebVar.f1() && z98.p(A13));
                I.l(R.drawable.msg_view_file, xo6.M0(2131749713, null), new tab(mebVar, (byte) 22), (mebVar.C2 == null || mebVar.p1() == j) ? false : true);
                I.m(R.drawable.msg_delete, new tab(mebVar, (byte) 23), xo6.M0(2131750097, null), mebVar.d1(), true);
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.d0(r8[0] + mebVar.v0, -cn.M(2.0f));
                mebVar.x0(view, I, false);
                break;
            default:
                mebVar.T1(true);
                break;
        }
    }
}

// default package

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class gt2 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ r28 c;

    public /* synthetic */ gt2(r28 r28Var, boolean z, byte b) {
        this.a = b;
        this.c = r28Var;
        this.b = z;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        d5b d5bVar;
        TLRPC.PhotoSize y;
        byte b = this.a;
        int i = 0;
        boolean z = this.b;
        r28 r28Var = this.c;
        switch (b) {
            case 0:
                ot2 ot2Var = (ot2) r28Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    xt2.f(new b61((FrameLayout) ot2Var.b, ot2Var.K0), 1, z);
                    ot2Var.m1.E(0);
                    break;
                } else {
                    boolean equals = TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text);
                    ViewGroup viewGroup = ot2Var.b;
                    if (!equals) {
                        k09.v((FrameLayout) viewGroup, ot2Var.K0, tL_error, false);
                        break;
                    } else {
                        xt2.f(new b61((FrameLayout) viewGroup, ot2Var.K0), 2, z);
                        ot2Var.m1.E(0);
                        break;
                    }
                }
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) r28Var;
                Integer num = (Integer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                RectF rectF = ProfileActivity.o7;
                if (!profileActivity.i2()) {
                    if (b61.a(profileActivity)) {
                        if (num.intValue() == 1) {
                            b61.l(null, profileActivity, z).j();
                        } else if (num.intValue() == 2) {
                            b61.l(im3.s(profileActivity.h1), profileActivity, z).j();
                        } else if (tL_error2 != null) {
                            b61.e0(tL_error2);
                        }
                    }
                    ba4 ba4Var = profileActivity.b2;
                    if (ba4Var != null) {
                        ba4Var.j();
                        break;
                    }
                }
                break;
            default:
                uub uubVar = (uub) r28Var;
                Bitmap bitmap = (Bitmap) obj2;
                int i2 = uubVar.c;
                if (obj != null && uubVar.t2 == null && !uubVar.a0 && uubVar.I()) {
                    if (!z) {
                        uubVar.i0(false, true);
                        uubVar.U0.a(uubVar.S1);
                        nm9 nm9Var = uubVar.S0;
                        boolean z2 = uubVar.S1 == 1;
                        nm9Var.r0 = -1.0f;
                        nm9Var.s0 = z2;
                        nm9Var.invalidate();
                        uubVar.d(false);
                        boolean z3 = obj instanceof l17;
                        if (!z3) {
                            if (obj instanceof crb) {
                                crb crbVar = (crb) obj;
                                if (crbVar.L == null && !crbVar.v()) {
                                    uubVar.i1.c("Failed to load draft");
                                    cq7.w1(i2).S1().w.b(crbVar);
                                    break;
                                } else {
                                    crbVar.J0 = uubVar.z0;
                                    crbVar.K0 = uubVar.A0;
                                    uubVar.S1 = crbVar.K ? 1 : 0;
                                    crbVar.M0 = bitmap;
                                    uubVar.P1 = false;
                                    uubVar.E0.n(crbVar);
                                    uubVar.O1 = crbVar;
                                    if (z3) {
                                        atb.a(i2, crbVar);
                                    }
                                    uubVar.J(1, true);
                                }
                            }
                        } else {
                            l17 l17Var = (l17) obj;
                            if (l17Var.b && !l17Var.d()) {
                                i = 1;
                            }
                            uubVar.S1 = i;
                            crb l = crb.l(l17Var);
                            l.M0 = bitmap;
                            l.J0 = uubVar.z0;
                            l.K0 = uubVar.A0;
                            l.z();
                            uubVar.P1 = true;
                            if (uubVar.E0.i()) {
                                uubVar.K1 = null;
                                l.P = 1.0f;
                                if (uubVar.E0.l(l)) {
                                    uubVar.O1 = crb.a(uubVar.E0.getLayout(), uubVar.E0.getContent());
                                }
                                uubVar.m0(true);
                            } else {
                                l.A();
                                uubVar.O1 = l;
                                if (z3) {
                                    atb.a(i2, l);
                                }
                                uubVar.J(1, true);
                            }
                        }
                    } else if (uubVar.O1 != null) {
                        uubVar.t();
                        uubVar.O1.j = true;
                        if (obj instanceof l17) {
                            ytb ytbVar = uubVar.z1;
                            ytbVar.U(ytbVar.b0(((l17) obj).I, false));
                        } else if (obj instanceof TLObject) {
                            ytb ytbVar2 = uubVar.z1;
                            TLObject tLObject = (TLObject) obj;
                            ytbVar2.V1 = true;
                            tc8 tc8Var = ytbVar2.v0;
                            float f = (!(tLObject instanceof TLRPC.Photo) || (y = mk4.y(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false)) == null) ? 1.0f : y.w / y.h;
                            if (f > 1.0f) {
                                float floor = (float) Math.floor(Math.max(ytbVar2.x1, tc8Var.getMeasuredWidth()) * 0.5d);
                                d5bVar = new d5b(floor, floor / f);
                            } else {
                                float floor2 = (float) Math.floor(Math.max(ytbVar2.y1, tc8Var.getMeasuredHeight()) * 0.5d);
                                d5bVar = new d5b(f * floor2, floor2);
                            }
                            sp8 sp8Var = new sp8(ytbVar2.getContext(), ytbVar2.V(), d5bVar, tLObject);
                            sp8Var.setDelegate(ytbVar2);
                            tc8Var.addView(sp8Var);
                            ytbVar2.W();
                            ytbVar2.U(sp8Var);
                        }
                        uubVar.d(false);
                    }
                    n35 n35Var = uubVar.Q0;
                    if (n35Var != null) {
                        uubVar.p2 = n35Var.e.d0();
                        uubVar.q2 = uubVar.Q0.getSelectedAlbum();
                        break;
                    }
                }
                break;
        }
    }
}

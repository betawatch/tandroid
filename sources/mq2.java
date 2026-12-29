// default package

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class mq2 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ax7 c;

    public /* synthetic */ mq2(ax7 ax7Var, boolean z, byte b) {
        this.a = b;
        this.c = ax7Var;
        this.b = z;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        owa owaVar;
        TLRPC.PhotoSize y;
        byte b = this.a;
        int i = 0;
        boolean z = this.b;
        ax7 ax7Var = this.c;
        switch (b) {
            case 0:
                uq2 uq2Var = (uq2) ax7Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    dr2.f(new v41((FrameLayout) uq2Var.b, uq2Var.K0), 1, z);
                    uq2Var.m1.E(0);
                    break;
                } else {
                    boolean equals = TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text);
                    ViewGroup viewGroup = uq2Var.b;
                    if (!equals) {
                        nu8.v((FrameLayout) viewGroup, uq2Var.K0, tL_error, false);
                        break;
                    } else {
                        dr2.f(new v41((FrameLayout) viewGroup, uq2Var.K0), 2, z);
                        uq2Var.m1.E(0);
                        break;
                    }
                }
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) ax7Var;
                Integer num = (Integer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                RectF rectF = ProfileActivity.o7;
                if (!profileActivity.i2()) {
                    if (v41.a(profileActivity)) {
                        if (num.intValue() == 1) {
                            v41.l(null, profileActivity, z).j();
                        } else if (num.intValue() == 2) {
                            v41.l(gj3.s(profileActivity.h1), profileActivity, z).j();
                        } else if (tL_error2 != null) {
                            v41.e0(tL_error2);
                        }
                    }
                    i64 i64Var = profileActivity.b2;
                    if (i64Var != null) {
                        i64Var.k();
                        break;
                    }
                }
                break;
            default:
                rlb rlbVar = (rlb) ax7Var;
                Bitmap bitmap = (Bitmap) obj2;
                int i2 = rlbVar.c;
                if (obj != null && rlbVar.t2 == null && !rlbVar.a0 && rlbVar.I()) {
                    if (!z) {
                        rlbVar.i0(false, true);
                        rlbVar.U0.a(rlbVar.S1);
                        vf9 vf9Var = rlbVar.S0;
                        boolean z2 = rlbVar.S1 == 1;
                        vf9Var.r0 = -1.0f;
                        vf9Var.s0 = z2;
                        vf9Var.invalidate();
                        rlbVar.d(false);
                        boolean z3 = obj instanceof bw6;
                        if (!z3) {
                            if (obj instanceof fib) {
                                fib fibVar = (fib) obj;
                                if (fibVar.L == null && !fibVar.v()) {
                                    rlbVar.i1.c("Failed to load draft");
                                    mk7.w1(i2).S1().w.b(fibVar);
                                    break;
                                } else {
                                    fibVar.J0 = rlbVar.z0;
                                    fibVar.K0 = rlbVar.A0;
                                    rlbVar.S1 = fibVar.K ? 1 : 0;
                                    fibVar.M0 = bitmap;
                                    rlbVar.P1 = false;
                                    rlbVar.E0.n(fibVar);
                                    rlbVar.O1 = fibVar;
                                    if (z3) {
                                        gb1.a(i2, fibVar);
                                    }
                                    rlbVar.J(1, true);
                                }
                            }
                        } else {
                            bw6 bw6Var = (bw6) obj;
                            if (bw6Var.b && !bw6Var.d()) {
                                i = 1;
                            }
                            rlbVar.S1 = i;
                            fib l = fib.l(bw6Var);
                            l.M0 = bitmap;
                            l.J0 = rlbVar.z0;
                            l.K0 = rlbVar.A0;
                            l.z();
                            rlbVar.P1 = true;
                            if (rlbVar.E0.i()) {
                                rlbVar.K1 = null;
                                l.P = 1.0f;
                                if (rlbVar.E0.l(l)) {
                                    rlbVar.O1 = fib.a(rlbVar.E0.getLayout(), rlbVar.E0.getContent());
                                }
                                rlbVar.m0(true);
                            } else {
                                l.A();
                                rlbVar.O1 = l;
                                if (z3) {
                                    gb1.a(i2, l);
                                }
                                rlbVar.J(1, true);
                            }
                        }
                    } else if (rlbVar.O1 != null) {
                        rlbVar.t();
                        rlbVar.O1.j = true;
                        if (obj instanceof bw6) {
                            wkb wkbVar = rlbVar.z1;
                            wkbVar.U(wkbVar.b0(((bw6) obj).I, false));
                        } else if (obj instanceof TLObject) {
                            wkb wkbVar2 = rlbVar.z1;
                            TLObject tLObject = (TLObject) obj;
                            wkbVar2.V1 = true;
                            m78 m78Var = wkbVar2.v0;
                            float f = (!(tLObject instanceof TLRPC.Photo) || (y = pg4.y(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false)) == null) ? 1.0f : y.w / y.h;
                            if (f > 1.0f) {
                                float floor = (float) Math.floor(Math.max(wkbVar2.x1, m78Var.getMeasuredWidth()) * 0.5d);
                                owaVar = new owa(floor, floor / f);
                            } else {
                                float floor2 = (float) Math.floor(Math.max(wkbVar2.y1, m78Var.getMeasuredHeight()) * 0.5d);
                                owaVar = new owa(f * floor2, floor2);
                            }
                            wj8 wj8Var = new wj8(wkbVar2.getContext(), wkbVar2.V(), owaVar, tLObject);
                            wj8Var.setDelegate(wkbVar2);
                            m78Var.addView(wj8Var);
                            wkbVar2.W();
                            wkbVar2.U(wj8Var);
                        }
                        rlbVar.d(false);
                    }
                    kz4 kz4Var = rlbVar.Q0;
                    if (kz4Var != null) {
                        rlbVar.p2 = kz4Var.e.d0();
                        rlbVar.q2 = rlbVar.Q0.getSelectedAlbum();
                        break;
                    }
                }
                break;
        }
    }
}

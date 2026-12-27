// default package

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class at2 implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ a38 c;

    public /* synthetic */ at2(a38 a38Var, boolean z, byte b) {
        this.a = b;
        this.c = a38Var;
        this.b = z;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        v5b v5bVar;
        TLRPC.PhotoSize y;
        byte b = this.a;
        int i = 0;
        boolean z = this.b;
        a38 a38Var = this.c;
        switch (b) {
            case 0:
                it2 it2Var = (it2) a38Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    rt2.f(new x51((FrameLayout) it2Var.b, it2Var.K0), 1, z);
                    it2Var.m1.E(0);
                    break;
                } else {
                    boolean equals = TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text);
                    ViewGroup viewGroup = it2Var.b;
                    if (!equals) {
                        g19.v((FrameLayout) viewGroup, it2Var.K0, tL_error, false);
                        break;
                    } else {
                        rt2.f(new x51((FrameLayout) viewGroup, it2Var.K0), 2, z);
                        it2Var.m1.E(0);
                        break;
                    }
                }
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) a38Var;
                Integer num = (Integer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                RectF rectF = ProfileActivity.o7;
                if (!profileActivity.i2()) {
                    if (x51.a(profileActivity)) {
                        if (num.intValue() == 1) {
                            x51.l(null, profileActivity, z).j();
                        } else if (num.intValue() == 2) {
                            x51.l(dm3.s(profileActivity.h1), profileActivity, z).j();
                        } else if (tL_error2 != null) {
                            x51.e0(tL_error2);
                        }
                    }
                    x94 x94Var = profileActivity.b2;
                    if (x94Var != null) {
                        x94Var.j();
                        break;
                    }
                }
                break;
            default:
                lvb lvbVar = (lvb) a38Var;
                Bitmap bitmap = (Bitmap) obj2;
                int i2 = lvbVar.c;
                if (obj != null && lvbVar.t2 == null && !lvbVar.a0 && lvbVar.I()) {
                    if (!z) {
                        lvbVar.i0(false, true);
                        lvbVar.U0.a(lvbVar.S1);
                        hn9 hn9Var = lvbVar.S0;
                        boolean z2 = lvbVar.S1 == 1;
                        hn9Var.r0 = -1.0f;
                        hn9Var.s0 = z2;
                        hn9Var.invalidate();
                        lvbVar.d(false);
                        boolean z3 = obj instanceof t17;
                        if (!z3) {
                            if (obj instanceof urb) {
                                urb urbVar = (urb) obj;
                                if (urbVar.L == null && !urbVar.v()) {
                                    lvbVar.i1.c("Failed to load draft");
                                    kq7.w1(i2).S1().w.b(urbVar);
                                    break;
                                } else {
                                    urbVar.J0 = lvbVar.z0;
                                    urbVar.K0 = lvbVar.A0;
                                    lvbVar.S1 = urbVar.K ? 1 : 0;
                                    urbVar.M0 = bitmap;
                                    lvbVar.P1 = false;
                                    lvbVar.E0.n(urbVar);
                                    lvbVar.O1 = urbVar;
                                    if (z3) {
                                        rtb.a(i2, urbVar);
                                    }
                                    lvbVar.J(1, true);
                                }
                            }
                        } else {
                            t17 t17Var = (t17) obj;
                            if (t17Var.b && !t17Var.d()) {
                                i = 1;
                            }
                            lvbVar.S1 = i;
                            urb l = urb.l(t17Var);
                            l.M0 = bitmap;
                            l.J0 = lvbVar.z0;
                            l.K0 = lvbVar.A0;
                            l.z();
                            lvbVar.P1 = true;
                            if (lvbVar.E0.i()) {
                                lvbVar.K1 = null;
                                l.P = 1.0f;
                                if (lvbVar.E0.l(l)) {
                                    lvbVar.O1 = urb.a(lvbVar.E0.getLayout(), lvbVar.E0.getContent());
                                }
                                lvbVar.m0(true);
                            } else {
                                l.A();
                                lvbVar.O1 = l;
                                if (z3) {
                                    rtb.a(i2, l);
                                }
                                lvbVar.J(1, true);
                            }
                        }
                    } else if (lvbVar.O1 != null) {
                        lvbVar.t();
                        lvbVar.O1.j = true;
                        if (obj instanceof t17) {
                            qub qubVar = lvbVar.z1;
                            qubVar.U(qubVar.b0(((t17) obj).I, false));
                        } else if (obj instanceof TLObject) {
                            qub qubVar2 = lvbVar.z1;
                            TLObject tLObject = (TLObject) obj;
                            qubVar2.V1 = true;
                            od8 od8Var = qubVar2.v0;
                            float f = (!(tLObject instanceof TLRPC.Photo) || (y = hk4.y(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false)) == null) ? 1.0f : y.w / y.h;
                            if (f > 1.0f) {
                                float floor = (float) Math.floor(Math.max(qubVar2.x1, od8Var.getMeasuredWidth()) * 0.5d);
                                v5bVar = new v5b(floor, floor / f);
                            } else {
                                float floor2 = (float) Math.floor(Math.max(qubVar2.y1, od8Var.getMeasuredHeight()) * 0.5d);
                                v5bVar = new v5b(f * floor2, floor2);
                            }
                            nq8 nq8Var = new nq8(qubVar2.getContext(), qubVar2.V(), v5bVar, tLObject);
                            nq8Var.setDelegate(qubVar2);
                            od8Var.addView(nq8Var);
                            qubVar2.W();
                            qubVar2.U(nq8Var);
                        }
                        lvbVar.d(false);
                    }
                    k35 k35Var = lvbVar.Q0;
                    if (k35Var != null) {
                        lvbVar.p2 = k35Var.e.d0();
                        lvbVar.q2 = lvbVar.Q0.getSelectedAlbum();
                        break;
                    }
                }
                break;
        }
    }
}

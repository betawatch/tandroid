// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class is1 extends mqc {
    public final /* synthetic */ byte W;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ is1(byte b, Context context, Object obj) {
        super(context, null);
        this.W = b;
        this.a0 = obj;
    }

    @Override // mqc
    public final int G() {
        switch (this.W) {
            case 10:
                return 12;
            default:
                return super.G();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    @Override // mqc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(MotionEvent motionEvent) {
        byte b;
        View F;
        int S;
        byte b2 = this.W;
        Object obj = this.a0;
        switch (b2) {
            case 0:
                ks1 ks1Var = ((bw1) obj).E1;
                return ks1Var != null && ks1Var.b > 0.5f;
            case 8:
                fhb fhbVar = (fhb) obj;
                View currentView = fhbVar.h1.getCurrentView();
                if (currentView instanceof ahb) {
                    if (getCurrentPosition() > 0) {
                        fhbVar.A0();
                    } else {
                        ahb ahbVar = (ahb) currentView;
                        ArrayList arrayList = ahbVar.M;
                        td9 td9Var = ahbVar.f;
                        if (ahbVar.a == 0 && motionEvent != null && (F = td9Var.F(motionEvent.getX(), motionEvent.getY() - ahbVar.e.getPaddingTop())) != null && (S = RecyclerView.S(F)) >= 0 && S < arrayList.size()) {
                            qgb qgbVar = (qgb) arrayList.get(S);
                            if (qgbVar.a == 3 && !qgbVar.n) {
                                boolean z = ag6.a0;
                                float x = motionEvent.getX();
                                if (!z ? x > pl.M(100.0f) : x < ahbVar.getWidth() - pl.M(100.0f)) {
                                    b = qgbVar.i;
                                    if (b != -1) {
                                        fhbVar.C1 = b;
                                        if (b == 3) {
                                            if (!fhbVar.n1.isEmpty() && !fhbVar.o1.isEmpty()) {
                                                fhbVar.D1 = b;
                                            }
                                        } else if (b != 4) {
                                            fhbVar.D1 = b;
                                        } else if (!fhbVar.j1.isEmpty() && !fhbVar.k1.isEmpty()) {
                                            fhbVar.D1 = b;
                                        }
                                        ahbVar.g(true);
                                        ahbVar.f(true);
                                    }
                                    if (b != -1) {
                                        return false;
                                    }
                                    fhbVar.A0();
                                }
                            }
                        }
                        b = -1;
                        if (b != -1) {
                        }
                        if (b != -1) {
                        }
                    }
                }
                return true;
            default:
                return super.c(motionEvent);
        }
    }

    @Override // mqc, android.view.View
    public final boolean canScrollHorizontally(int i) {
        switch (this.W) {
            case 4:
                return false;
            default:
                return super.canScrollHorizontally(i);
        }
    }

    @Override // mqc
    public final boolean d(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
                return getCurrentPosition() != 2;
            case 4:
                lr7 lr7Var = (lr7) this.a0;
                hr7[] hr7VarArr = lr7Var.b;
                int length = hr7VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        gr7 gr7Var = hr7VarArr[i].g;
                        if (!xq8.A(gr7Var) || !gr7Var.u3) {
                            i++;
                        }
                    } else if (!lr7Var.X0(false)) {
                        return true;
                    }
                }
                return false;
            default:
                return super.d(motionEvent);
        }
    }

    @Override // mqc
    public final boolean g(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
            case 4:
            case 7:
                return false;
            default:
                return super.g(motionEvent);
        }
    }

    @Override // mqc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.W) {
            case 0:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // mqc
    public final void s(View view, View view2, int i, int i2) {
        switch (this.W) {
            case 8:
                fhb fhbVar = (fhb) this.a0;
                if (fhbVar.d) {
                    fhbVar.A0();
                    break;
                }
                break;
        }
    }

    @Override // mqc
    public final void t() {
        switch (this.W) {
            case 1:
                if (getCurrentPosition() == 1) {
                    ((oq2) this.a0).q1.d.g3.O(false);
                    break;
                }
                break;
        }
    }

    @Override // mqc
    public final void u() {
        bi9 bi9Var;
        switch (this.W) {
            case 4:
                lr7 lr7Var = (lr7) this.a0;
                if (lr7Var.N && TextUtils.isEmpty(lr7Var.R)) {
                    lr7Var.v0();
                    break;
                }
                break;
            case 7:
                if ((getCurrentView() instanceof ci9) && (bi9Var = ((ci9) getCurrentView()).n) != null) {
                    pl.v1(bi9Var);
                    break;
                }
                break;
        }
    }

    @Override // mqc
    public final void v(boolean z) {
        int i;
        is1 is1Var;
        byte b = this.W;
        Object obj = this.a0;
        switch (b) {
            case 0:
                bw1 bw1Var = (bw1) obj;
                bw1Var.m1.getClass();
                bw1Var.m1.getClass();
                bw1Var.x5();
                break;
            case 1:
                ((oq2) obj).b.invalidate();
                break;
            case 2:
                ez3 ez3Var = (ez3) obj;
                is1 is1Var2 = ez3Var.l1;
                dz3 dz3Var = ez3Var.m1;
                if (dz3Var != null) {
                    dz3Var.G = is1Var2.getPositionAnimated();
                    dz3Var.invalidate();
                }
                ez3Var.b.invalidate();
                invalidate();
                ez3.y1 = is1Var2.getCurrentPosition();
                break;
            case 3:
                ((gp7) obj).b.invalidate();
                break;
            case 4:
                lr7 lr7Var = (lr7) obj;
                yq7 yq7Var = lr7Var.y;
                if (yq7Var != null && (is1Var = lr7Var.x) != null && !yq7Var.Q) {
                    int currentPosition = is1Var.getCurrentPosition();
                    float positionAnimated = lr7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    yq7 yq7Var2 = lr7Var.y;
                    if (abs < 0.001f) {
                        yq7Var2.j(1.0f, currentPosition);
                    } else {
                        yq7Var2.j(abs, positionAnimated > f ? currentPosition + 1 : currentPosition - 1);
                    }
                }
                lr7Var.Z1();
                int currentPosition2 = getCurrentPosition();
                lr7Var.x1(currentPosition2);
                if (currentPosition2 != lr7Var.f0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    lr7Var.f0 = currentPosition2;
                    if (!lr7Var.g0) {
                        lr7Var.h0 = true;
                        i = ((e) lr7Var).currentAccount;
                        boolean z2 = currentPosition2 == 1;
                        es7 e = es7.e(i);
                        if (e.c != z2) {
                            e.c = z2;
                            e.o(i);
                            TL_feed.TL_feed_setSelectedTab tL_feed_setSelectedTab = new TL_feed.TL_feed_setSelectedTab();
                            tL_feed_setSelectedTab.open_added = z2;
                            ConnectionsManager.getInstance(i).sendRequest(tL_feed_setSelectedTab, new dx0(i, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != lr7Var.e0) {
                    lr7Var.e0 = currentPosition2;
                    lr7Var.p1(currentPosition2);
                    lr7Var.P1(currentPosition2);
                    lr7Var.W1(currentPosition2, true);
                    lr7Var.U1(true);
                    break;
                }
                break;
            case 5:
                pa8 pa8Var = (pa8) obj;
                float positionAnimated2 = pa8Var.J.getPositionAnimated();
                pa8Var.N.setSelected(positionAnimated2);
                pa8Var.e.setProgressToGradient(1.0f - p1f.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                pa8Var.K0();
                ia8 F0 = pa8Var.F0();
                b61 b61Var = pa8Var.R;
                if (b61Var != null && F0 != null && F0 != pa8Var.S) {
                    pa8Var.S = F0;
                    nm4 nm4Var = F0.e;
                    b61Var.i((CharSequence) nm4Var.b, true, true);
                    pa8Var.R.g((SpannableStringBuilder) nm4Var.c, true);
                    break;
                }
                break;
            case 6:
                ((xo8) obj).e();
                break;
            case 7:
                ((di9) obj).b.invalidate();
                break;
            case 8:
                ((fhb) obj).b.invalidate();
                break;
            case 9:
                ((y0c) obj).e();
                break;
            default:
                pyc pycVar = (pyc) obj;
                pycVar.j1();
                t0d t0dVar = pycVar.p0;
                if (t0dVar != null && t0dVar.i1) {
                    t0dVar.h0();
                    break;
                }
                break;
        }
    }

    @Override // mqc
    public final void x(int i) {
        h1d h1dVar;
        switch (this.W) {
            case 10:
                pyc pycVar = (pyc) this.a0;
                pycVar.k0 = i;
                if (i != 1 && (h1dVar = pycVar.o0) != null) {
                    h1dVar.b(false);
                }
                if (i == 1) {
                    pycVar.x0.post(new wwc(pycVar, (byte) 9));
                    break;
                }
                break;
        }
    }

    @Override // mqc
    public final void z(int i) {
        switch (this.W) {
            case 0:
                if (i == 0) {
                    bw1 bw1Var = (bw1) this.a0;
                    if (bw1Var.H1) {
                        bw1Var.H1 = false;
                        bw1Var.F1.h.clear();
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ is1(e eVar, Context context, hvb hvbVar, byte b) {
        super(context, hvbVar);
        this.W = b;
        this.a0 = eVar;
    }
}

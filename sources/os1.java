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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class os1 extends tqc {
    public final /* synthetic */ byte W;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ os1(byte b, Context context, Object obj) {
        super(context, null);
        this.W = b;
        this.a0 = obj;
    }

    @Override // tqc
    public final void A(int i) {
        switch (this.W) {
            case 0:
                if (i == 0) {
                    gw1 gw1Var = (gw1) this.a0;
                    if (gw1Var.H1) {
                        gw1Var.H1 = false;
                        gw1Var.F1.h.clear();
                        break;
                    }
                }
                break;
        }
    }

    @Override // tqc
    public final int H() {
        switch (this.W) {
            case 10:
                return 12;
            default:
                return super.H();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    @Override // tqc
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
                qs1 qs1Var = ((gw1) obj).E1;
                return qs1Var != null && qs1Var.b > 0.5f;
            case 8:
                ohb ohbVar = (ohb) obj;
                View currentView = ohbVar.h1.getCurrentView();
                if (currentView instanceof jhb) {
                    if (getCurrentPosition() > 0) {
                        ohbVar.A0();
                    } else {
                        jhb jhbVar = (jhb) currentView;
                        ArrayList arrayList = jhbVar.M;
                        ce9 ce9Var = jhbVar.f;
                        if (jhbVar.a == 0 && motionEvent != null && (F = ce9Var.F(motionEvent.getX(), motionEvent.getY() - jhbVar.e.getPaddingTop())) != null && (S = RecyclerView.S(F)) >= 0 && S < arrayList.size()) {
                            zgb zgbVar = (zgb) arrayList.get(S);
                            if (zgbVar.a == 3 && !zgbVar.n) {
                                boolean z = fg6.a0;
                                float x = motionEvent.getX();
                                if (!z ? x > ul.M(100.0f) : x < jhbVar.getWidth() - ul.M(100.0f)) {
                                    b = zgbVar.i;
                                    if (b != -1) {
                                        ohbVar.C1 = b;
                                        if (b == 3) {
                                            if (!ohbVar.n1.isEmpty() && !ohbVar.o1.isEmpty()) {
                                                ohbVar.D1 = b;
                                            }
                                        } else if (b != 4) {
                                            ohbVar.D1 = b;
                                        } else if (!ohbVar.j1.isEmpty() && !ohbVar.k1.isEmpty()) {
                                            ohbVar.D1 = b;
                                        }
                                        jhbVar.g(true);
                                        jhbVar.f(true);
                                    }
                                    if (b != -1) {
                                        return false;
                                    }
                                    ohbVar.A0();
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

    @Override // tqc, android.view.View
    public final boolean canScrollHorizontally(int i) {
        switch (this.W) {
            case 4:
                return false;
            default:
                return super.canScrollHorizontally(i);
        }
    }

    @Override // tqc
    public final boolean d(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
                return getCurrentPosition() != 2;
            case 4:
                rr7 rr7Var = (rr7) this.a0;
                return (rr7Var.W0() || rr7Var.Y0(false)) ? false : true;
            default:
                return super.d(motionEvent);
        }
    }

    @Override // tqc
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

    @Override // tqc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.W) {
            case 0:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // tqc
    public final void s(View view, View view2, int i, int i2) {
        switch (this.W) {
            case 8:
                ohb ohbVar = (ohb) this.a0;
                if (ohbVar.d) {
                    ohbVar.A0();
                    break;
                }
                break;
        }
    }

    @Override // tqc
    public final void t() {
        switch (this.W) {
            case 1:
                if (getCurrentPosition() == 1) {
                    ((sq2) this.a0).q1.d.h3.O(false);
                    break;
                }
                break;
        }
    }

    @Override // tqc
    public final void u() {
        mi9 mi9Var;
        switch (this.W) {
            case 4:
                rr7 rr7Var = (rr7) this.a0;
                if (rr7Var.N && TextUtils.isEmpty(rr7Var.R)) {
                    rr7Var.v0();
                    break;
                }
                break;
            case 7:
                if ((getCurrentView() instanceof ni9) && (mi9Var = ((ni9) getCurrentView()).n) != null) {
                    ul.v1(mi9Var);
                    break;
                }
                break;
        }
    }

    @Override // tqc
    public final void w(boolean z) {
        int i;
        os1 os1Var;
        byte b = this.W;
        Object obj = this.a0;
        switch (b) {
            case 0:
                ((gw1) obj).x5();
                break;
            case 1:
                ((sq2) obj).b.invalidate();
                break;
            case 2:
                iz3 iz3Var = (iz3) obj;
                os1 os1Var2 = iz3Var.l1;
                hz3 hz3Var = iz3Var.m1;
                if (hz3Var != null) {
                    hz3Var.G = os1Var2.getPositionAnimated();
                    hz3Var.invalidate();
                }
                iz3Var.b.invalidate();
                invalidate();
                iz3.y1 = os1Var2.getCurrentPosition();
                break;
            case 3:
                ((mp7) obj).b.invalidate();
                break;
            case 4:
                rr7 rr7Var = (rr7) obj;
                er7 er7Var = rr7Var.y;
                if (er7Var != null && (os1Var = rr7Var.x) != null && !er7Var.Q) {
                    int currentPosition = os1Var.getCurrentPosition();
                    float positionAnimated = rr7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    er7 er7Var2 = rr7Var.y;
                    if (abs < 0.001f) {
                        er7Var2.j(1.0f, currentPosition);
                    } else {
                        er7Var2.j(abs, positionAnimated > f ? currentPosition + 1 : currentPosition - 1);
                    }
                }
                rr7Var.b2();
                int currentPosition2 = getCurrentPosition();
                rr7Var.A1(currentPosition2);
                if (currentPosition2 != rr7Var.f0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    rr7Var.f0 = currentPosition2;
                    if (!rr7Var.g0) {
                        rr7Var.h0 = true;
                        i = ((e) rr7Var).currentAccount;
                        boolean z2 = currentPosition2 == 1;
                        ks7 e = ks7.e(i);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(i);
                            TL_feed.TL_feed_setSelectedTab tL_feed_setSelectedTab = new TL_feed.TL_feed_setSelectedTab();
                            tL_feed_setSelectedTab.open_added = z2;
                            ConnectionsManager.getInstance(i).sendRequest(tL_feed_setSelectedTab, new ix0(i, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != rr7Var.e0) {
                    rr7Var.e0 = currentPosition2;
                    rr7Var.s1(currentPosition2);
                    rr7Var.S1(currentPosition2);
                    rr7Var.Y1(currentPosition2, true);
                    rr7Var.W1(true);
                    break;
                }
                break;
            case 5:
                wa8 wa8Var = (wa8) obj;
                float positionAnimated2 = wa8Var.J.getPositionAnimated();
                wa8Var.N.setSelected(positionAnimated2);
                wa8Var.e.setProgressToGradient(1.0f - t1f.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                wa8Var.K0();
                pa8 F0 = wa8Var.F0();
                g61 g61Var = wa8Var.R;
                if (g61Var != null && F0 != null && F0 != wa8Var.S) {
                    wa8Var.S = F0;
                    xp4 xp4Var = F0.e;
                    g61Var.i((CharSequence) xp4Var.b, true, true);
                    wa8Var.R.g((SpannableStringBuilder) xp4Var.c, true);
                    break;
                }
                break;
            case 6:
                ((fp8) obj).e();
                break;
            case 7:
                ((oi9) obj).b.invalidate();
                break;
            case 8:
                ((ohb) obj).b.invalidate();
                break;
            case 9:
                ((f1c) obj).e();
                break;
            default:
                wyc wycVar = (wyc) obj;
                wycVar.j1();
                a1d a1dVar = wycVar.p0;
                if (a1dVar != null && a1dVar.i1) {
                    a1dVar.h0();
                    break;
                }
                break;
        }
    }

    @Override // tqc
    public final void y(int i) {
        o1d o1dVar;
        switch (this.W) {
            case 10:
                wyc wycVar = (wyc) this.a0;
                wycVar.k0 = i;
                if (i != 1 && (o1dVar = wycVar.o0) != null) {
                    o1dVar.b(false);
                }
                if (i == 1) {
                    wycVar.x0.post(new dxc(wycVar, (byte) 9));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ os1(e eVar, Context context, nvb nvbVar, byte b) {
        super(context, nvbVar);
        this.W = b;
        this.a0 = eVar;
    }
}

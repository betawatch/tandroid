// default package

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class kt extends zo9 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ kt(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // zo9
    public final void d(Rect rect, View view, RecyclerView recyclerView, mp9 mp9Var) {
        int U;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ot otVar = (ot) obj;
                int b2 = recyclerView.W(view).b();
                if (b2 == 0) {
                    rect.left = an.M(18.0f);
                }
                if (b2 != otVar.getAdapter().b() - 1) {
                    int b3 = otVar.getAdapter().b();
                    if (b3 != 4) {
                        rect.right = an.M(24.0f);
                        break;
                    } else {
                        rect.right = ((otVar.getWidth() - an.M(36.0f)) - (an.M(58.0f) * b3)) / (b3 - 1);
                        break;
                    }
                } else {
                    rect.right = an.M(18.0f);
                    break;
                }
            case 1:
                yt0 yt0Var = (yt0) obj;
                if (!(view instanceof v1b)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    yt0Var.a((v1b) view);
                    int i = yt0Var.f.b;
                    rect.set(0, 0, i, i);
                    break;
                }
            case 2:
                rx1 rx1Var = (rx1) obj;
                rect.bottom = 0;
                rect.top = 0;
                if (!(view instanceof zn1) || !pxa.B0) {
                    if (view instanceof wf2) {
                        wf2 wf2Var = (wf2) view;
                        if (pxa.B0 && rx1Var.H0 != null) {
                            rx1Var.id(wf2Var, RecyclerView.U(view) - rx1Var.H0.N);
                        }
                        rect.top = wf2Var.getCompactMessageSpacing();
                        qh7 currentMessagesGroup = wf2Var.getCurrentMessagesGroup();
                        if (currentMessagesGroup != null) {
                            ArrayList arrayList = currentMessagesGroup.e;
                            nh7 currentPosition = wf2Var.getCurrentPosition();
                            if (currentPosition != null && currentPosition.m != null) {
                                Point point = an.q;
                                float max = Math.max(point.x, point.y) * 0.5f;
                                int extraInsetHeight = wf2Var.getExtraInsetHeight();
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= currentPosition.m.length) {
                                        int round = (Math.round(an.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                        int size = arrayList.size();
                                        while (true) {
                                            if (r5 < size) {
                                                nh7 nh7Var = (nh7) arrayList.get(r5);
                                                byte b4 = nh7Var.c;
                                                byte b5 = currentPosition.c;
                                                if (b4 != b5 || ((nh7Var.a == currentPosition.a && nh7Var.b == currentPosition.b && b4 == b5 && nh7Var.d == currentPosition.d) || b4 != b5)) {
                                                    r5++;
                                                } else {
                                                    round = de9.f(4.0f, (int) Math.ceil(max * nh7Var.f), round);
                                                }
                                            }
                                        }
                                        rect.bottom = -round;
                                        break;
                                    } else {
                                        extraInsetHeight += (int) Math.ceil(r1[i2] * max);
                                        i2++;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    int M = an.M(2.0f);
                    rect.bottom = M;
                    rect.top = M;
                    break;
                }
                break;
            case 3:
                if (RecyclerView.U(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = an.M(4.0f);
                    break;
                }
                break;
            case 4:
                nt3 nt3Var = (nt3) obj;
                if (nt3Var.J0 > 0.0f && RecyclerView.U(view) == 0) {
                    rect.bottom += (int) nt3Var.J0;
                    break;
                }
                break;
            case 5:
                rect.right = ((h34) obj).e.C1(RecyclerView.U(view)) ? 0 : an.M(4.0f);
                rect.bottom = an.M(4.0f);
                break;
            case 6:
                boolean z = view instanceof h54;
                fy fyVar = ((i54) obj).p1;
                if (!z) {
                    fyVar.getClass();
                    if (RecyclerView.U(view) == 1) {
                        rect.top = an.M(14.0f);
                        break;
                    }
                } else {
                    rect.left = -fyVar.getPaddingLeft();
                    rect.right = -fyVar.getPaddingRight();
                    break;
                }
                break;
            case 7:
                j94 j94Var = (j94) obj;
                w74 w74Var = j94Var.T;
                if (!(view instanceof dnb)) {
                    if (!(view instanceof oo9) && !(view instanceof b84)) {
                        if (view instanceof vg0) {
                            rect.bottom = an.M(12.0f);
                            break;
                        }
                    } else {
                        rect.left = -w74Var.getPaddingLeft();
                        rect.right = -w74Var.getPaddingRight();
                        if (view instanceof b84) {
                            rect.top = an.M(8.0f);
                            break;
                        }
                    }
                } else {
                    rect.left = an.M(5.0f);
                    rect.right = an.M(5.0f);
                    if (RecyclerView.U(view) + 1 > j94Var.V.I && !mfe.h(j94Var.g1).p() && !j94Var.Y0) {
                        rect.top = an.M(10.0f);
                        break;
                    }
                }
                break;
            case 8:
                p42 p42Var = (p42) obj;
                rect.set(0, 0, p42Var.b, (!(view.getLayoutParams() instanceof qh5) || ((qh5) view.getLayoutParams()).f == 1) ? p42Var.b : 0);
                break;
            case 9:
                rect.left = 0;
                rect.right = 0;
                rect.top = 0;
                rect.bottom = 0;
                ap9 layoutManager = recyclerView.getLayoutManager();
                df7 df7Var = ((cf7) obj).m3;
                if (layoutManager == df7Var.d && (U = RecyclerView.U(view)) != 0 && !df7Var.f.N()) {
                    if (df7Var.f.I() == null && df7Var.f.Y == null) {
                        rect.top = an.M(2.0f);
                    } else {
                        U--;
                        xe7 xe7Var = df7Var.d;
                        xe7Var.z1();
                        if (U > xe7Var.U) {
                            rect.top = an.M(2.0f);
                        }
                    }
                    rect.right = df7Var.d.C1(U) ? 0 : an.M(2.0f);
                    break;
                }
                break;
            case 10:
                if (RecyclerView.U(view) == ((fj7) obj).c.size() - 1) {
                    rect.bottom = an.M(4.0f);
                    break;
                }
                break;
            case 11:
                super.d(rect, view, recyclerView, mp9Var);
                gw7 gw7Var = (gw7) obj;
                if (RecyclerView.U(view) == gw7Var.W1.size()) {
                    rect.bottom = gw7Var.f2;
                    break;
                }
                break;
            case 12:
                int U2 = RecyclerView.U(view);
                rk8 rk8Var = (rk8) obj;
                int i3 = rk8Var.f0;
                if (U2 >= i3) {
                    int i4 = rk8Var.j0;
                    if (U2 < i3 + i4) {
                        int i5 = U2 - i3;
                        int i6 = i5 / 3;
                        boolean z2 = i6 == 0;
                        boolean z3 = i6 == (i4 - 1) / 3;
                        int i7 = i5 % 3;
                        boolean z4 = i7 == 0;
                        boolean z5 = i7 == 2;
                        rect.top = z2 ? an.M(8.0f) : 0;
                        rect.bottom = z3 ? an.M(8.0f) : 0;
                        rect.left = z4 ? an.M(10.0f) : 0;
                        rect.right = z5 ? an.M(10.0f) : 0;
                        break;
                    }
                }
                break;
            case 13:
                super.d(rect, view, recyclerView, mp9Var);
                yka ykaVar = (yka) obj;
                if (RecyclerView.U(view) == ykaVar.X1.size()) {
                    rect.bottom = ykaVar.j2;
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, mp9Var);
                gge ggeVar = (gge) obj;
                if (RecyclerView.U(view) == ggeVar.Z1.size()) {
                    rect.bottom = ggeVar.j2;
                    break;
                }
                break;
        }
    }
}

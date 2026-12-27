// default package

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kt extends ao9 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ kt(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ao9
    public final void d(Rect rect, View view, RecyclerView recyclerView, no9 no9Var) {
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
                if (!(view instanceof w0b)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    yt0Var.a((w0b) view);
                    int i = yt0Var.f.b;
                    rect.set(0, 0, i, i);
                    break;
                }
            case 2:
                qx1 qx1Var = (qx1) obj;
                rect.bottom = 0;
                rect.top = 0;
                if (!(view instanceof yn1) || !pwa.B0) {
                    if (view instanceof vf2) {
                        vf2 vf2Var = (vf2) view;
                        if (pwa.B0 && qx1Var.H0 != null) {
                            qx1Var.id(vf2Var, RecyclerView.U(view) - qx1Var.H0.N);
                        }
                        rect.top = vf2Var.getCompactMessageSpacing();
                        ch7 currentMessagesGroup = vf2Var.getCurrentMessagesGroup();
                        if (currentMessagesGroup != null) {
                            ArrayList arrayList = currentMessagesGroup.e;
                            zg7 currentPosition = vf2Var.getCurrentPosition();
                            if (currentPosition != null && currentPosition.m != null) {
                                Point point = an.q;
                                float max = Math.max(point.x, point.y) * 0.5f;
                                int extraInsetHeight = vf2Var.getExtraInsetHeight();
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= currentPosition.m.length) {
                                        int round = (Math.round(an.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                        int size = arrayList.size();
                                        while (true) {
                                            if (r5 < size) {
                                                zg7 zg7Var = (zg7) arrayList.get(r5);
                                                byte b4 = zg7Var.c;
                                                byte b5 = currentPosition.c;
                                                if (b4 != b5 || ((zg7Var.a == currentPosition.a && zg7Var.b == currentPosition.b && b4 == b5 && zg7Var.d == currentPosition.d) || b4 != b5)) {
                                                    r5++;
                                                } else {
                                                    round = dd9.f(4.0f, (int) Math.ceil(max * zg7Var.f), round);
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
                mt3 mt3Var = (mt3) obj;
                if (mt3Var.J0 > 0.0f && RecyclerView.U(view) == 0) {
                    rect.bottom += (int) mt3Var.J0;
                    break;
                }
                break;
            case 5:
                rect.right = ((g34) obj).e.C1(RecyclerView.U(view)) ? 0 : an.M(4.0f);
                rect.bottom = an.M(4.0f);
                break;
            case 6:
                boolean z = view instanceof g54;
                fy fyVar = ((h54) obj).p1;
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
                i94 i94Var = (i94) obj;
                v74 v74Var = i94Var.T;
                if (!(view instanceof emb)) {
                    if (!(view instanceof pn9) && !(view instanceof a84)) {
                        if (view instanceof vg0) {
                            rect.bottom = an.M(12.0f);
                            break;
                        }
                    } else {
                        rect.left = -v74Var.getPaddingLeft();
                        rect.right = -v74Var.getPaddingRight();
                        if (view instanceof a84) {
                            rect.top = an.M(8.0f);
                            break;
                        }
                    }
                } else {
                    rect.left = an.M(5.0f);
                    rect.right = an.M(5.0f);
                    if (RecyclerView.U(view) + 1 > i94Var.V.I && !aee.h(i94Var.g1).p() && !i94Var.Y0) {
                        rect.top = an.M(10.0f);
                        break;
                    }
                }
                break;
            case 8:
                o42 o42Var = (o42) obj;
                rect.set(0, 0, o42Var.b, (!(view.getLayoutParams() instanceof oh5) || ((oh5) view.getLayoutParams()).f == 1) ? o42Var.b : 0);
                break;
            case 9:
                rect.left = 0;
                rect.right = 0;
                rect.top = 0;
                rect.bottom = 0;
                bo9 layoutManager = recyclerView.getLayoutManager();
                pe7 pe7Var = ((oe7) obj).m3;
                if (layoutManager == pe7Var.d && (U = RecyclerView.U(view)) != 0 && !pe7Var.f.N()) {
                    if (pe7Var.f.I() == null && pe7Var.f.Y == null) {
                        rect.top = an.M(2.0f);
                    } else {
                        U--;
                        je7 je7Var = pe7Var.d;
                        je7Var.z1();
                        if (U > je7Var.U) {
                            rect.top = an.M(2.0f);
                        }
                    }
                    rect.right = pe7Var.d.C1(U) ? 0 : an.M(2.0f);
                    break;
                }
                break;
            case 10:
                if (RecyclerView.U(view) == ((ri7) obj).c.size() - 1) {
                    rect.bottom = an.M(4.0f);
                    break;
                }
                break;
            case 11:
                super.d(rect, view, recyclerView, no9Var);
                sv7 sv7Var = (sv7) obj;
                if (RecyclerView.U(view) == sv7Var.W1.size()) {
                    rect.bottom = sv7Var.f2;
                    break;
                }
                break;
            case 12:
                int U2 = RecyclerView.U(view);
                qj8 qj8Var = (qj8) obj;
                int i3 = qj8Var.f0;
                if (U2 >= i3) {
                    int i4 = qj8Var.j0;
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
                super.d(rect, view, recyclerView, no9Var);
                yja yjaVar = (yja) obj;
                if (RecyclerView.U(view) == yjaVar.X1.size()) {
                    rect.bottom = yjaVar.j2;
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, no9Var);
                uee ueeVar = (uee) obj;
                if (RecyclerView.U(view) == ueeVar.Z1.size()) {
                    rect.bottom = ueeVar.j2;
                    break;
                }
                break;
        }
    }
}

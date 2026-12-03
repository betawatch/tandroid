// default package

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class bs1 extends yc9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ bs1(byte b) {
        this.a = b;
    }

    @Override // yc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ld9 ld9Var) {
        ld2 ld2Var;
        n87 currentMessagesGroup;
        ld2 ld2Var2;
        n87 currentMessagesGroup2;
        ld2 ld2Var3;
        n87 currentMessagesGroup3;
        ld2 ld2Var4;
        n87 currentMessagesGroup4;
        switch (this.a) {
            case 0:
                rect.bottom = 0;
                if ((view instanceof ld2) && (currentMessagesGroup = (ld2Var = (ld2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList = currentMessagesGroup.e;
                    k87 currentPosition = ld2Var.getCurrentPosition();
                    if (currentPosition != null && currentPosition.m != null) {
                        Point point = ol.q;
                        float max = Math.max(point.x, point.y) * 0.5f;
                        int extraInsetHeight = ld2Var.getExtraInsetHeight();
                        int i = 0;
                        while (true) {
                            if (i >= currentPosition.m.length) {
                                int round = (Math.round(ol.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                int size = arrayList.size();
                                while (true) {
                                    if (r8 < size) {
                                        k87 k87Var = (k87) arrayList.get(r8);
                                        byte b = k87Var.c;
                                        byte b2 = currentPosition.c;
                                        if (b != b2 || ((k87Var.a == currentPosition.a && k87Var.b == currentPosition.b && b == b2 && k87Var.d == currentPosition.d) || b != b2)) {
                                            r8++;
                                        } else {
                                            round = cn9.f(4.0f, (int) Math.ceil(max * k87Var.f), round);
                                        }
                                    }
                                }
                                rect.bottom = -round;
                                break;
                            } else {
                                extraInsetHeight += (int) Math.ceil(r1[i] * max);
                                i++;
                            }
                        }
                    }
                }
                break;
            case 1:
                int T = RecyclerView.T(view);
                rect.setEmpty();
                if (T != 1) {
                    if (T == 2) {
                        rect.left = ol.M(31.0f) + (-ol.M(85.0f));
                        break;
                    }
                } else {
                    rect.left = ol.M(31.0f) + (-ol.M(85.0f));
                    break;
                }
                break;
            case 2:
                rect.right = ol.M(2.0f);
                break;
            case 3:
                rect.right = ol.M(2.0f);
                break;
            case 4:
                super.d(rect, view, recyclerView, ld9Var);
                int S = RecyclerView.S(view);
                rect.left = ol.M(8.0f);
                if (S == ld9Var.b() - 1) {
                    rect.right = ol.M(10.0f);
                }
                if (S == 0) {
                    rect.left = ol.M(10.0f);
                    break;
                }
                break;
            case 5:
                int M = ol.M(4.0f);
                rect.top = 0;
                rect.bottom = M;
                rect.right = M;
                rect.left = M;
                if (RecyclerView.S(view) % 3 != 2) {
                    rect.right = 0;
                    break;
                }
                break;
            case 6:
                int M2 = ol.M(5.0f);
                rect.right = M2;
                rect.bottom = M2;
                break;
            case 7:
                rect.top = ol.M(6.0f);
                break;
            case 8:
                rect.bottom = 0;
                if ((view instanceof ld2) && (currentMessagesGroup2 = (ld2Var2 = (ld2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList2 = currentMessagesGroup2.e;
                    k87 currentPosition2 = ld2Var2.getCurrentPosition();
                    if (currentPosition2 != null && currentPosition2.m != null) {
                        Point point2 = ol.q;
                        float max2 = Math.max(point2.x, point2.y) * 0.5f;
                        int extraInsetHeight2 = ld2Var2.getExtraInsetHeight();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= currentPosition2.m.length) {
                                int round2 = (Math.round(ol.p * 7.0f) * (currentPosition2.d - currentPosition2.c)) + extraInsetHeight2;
                                int size2 = arrayList2.size();
                                while (true) {
                                    if (r8 < size2) {
                                        k87 k87Var2 = (k87) arrayList2.get(r8);
                                        byte b3 = k87Var2.c;
                                        byte b4 = currentPosition2.c;
                                        if (b3 != b4 || ((k87Var2.a == currentPosition2.a && k87Var2.b == currentPosition2.b && b3 == b4 && k87Var2.d == currentPosition2.d) || b3 != b4)) {
                                            r8++;
                                        } else {
                                            round2 = cn9.f(4.0f, (int) Math.ceil(max2 * k87Var2.f), round2);
                                        }
                                    }
                                }
                                rect.bottom = -round2;
                                break;
                            } else {
                                extraInsetHeight2 += (int) Math.ceil(r1[i2] * max2);
                                i2++;
                            }
                        }
                    }
                }
                break;
            case 9:
                rect.bottom = 0;
                if ((view instanceof ld2) && (currentMessagesGroup3 = (ld2Var3 = (ld2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList3 = currentMessagesGroup3.e;
                    k87 currentPosition3 = ld2Var3.getCurrentPosition();
                    if (currentPosition3 != null && currentPosition3.m != null) {
                        Point point3 = ol.q;
                        float max3 = Math.max(point3.x, point3.y) * 0.5f;
                        int extraInsetHeight3 = ld2Var3.getExtraInsetHeight();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= currentPosition3.m.length) {
                                int round3 = (Math.round(ol.p * 7.0f) * (currentPosition3.d - currentPosition3.c)) + extraInsetHeight3;
                                int size3 = arrayList3.size();
                                while (true) {
                                    if (r8 < size3) {
                                        k87 k87Var3 = (k87) arrayList3.get(r8);
                                        byte b5 = k87Var3.c;
                                        byte b6 = currentPosition3.c;
                                        if (b5 != b6 || ((k87Var3.a == currentPosition3.a && k87Var3.b == currentPosition3.b && b5 == b6 && k87Var3.d == currentPosition3.d) || b5 != b6)) {
                                            r8++;
                                        } else {
                                            round3 = cn9.f(4.0f, (int) Math.ceil(max3 * k87Var3.f), round3);
                                        }
                                    }
                                }
                                rect.bottom = -round3;
                                break;
                            } else {
                                extraInsetHeight3 += (int) Math.ceil(r1[i3] * max3);
                                i3++;
                            }
                        }
                    }
                }
                break;
            case 10:
                rect.bottom = 0;
                if ((view instanceof ld2) && (currentMessagesGroup4 = (ld2Var4 = (ld2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList4 = currentMessagesGroup4.e;
                    k87 currentPosition4 = ld2Var4.getCurrentPosition();
                    if (currentPosition4 != null && currentPosition4.m != null) {
                        Point point4 = ol.q;
                        float max4 = Math.max(point4.x, point4.y) * 0.5f;
                        int extraInsetHeight4 = ld2Var4.getExtraInsetHeight();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= currentPosition4.m.length) {
                                int round4 = (Math.round(ol.p * 7.0f) * (currentPosition4.d - currentPosition4.c)) + extraInsetHeight4;
                                int size4 = arrayList4.size();
                                while (true) {
                                    if (r8 < size4) {
                                        k87 k87Var4 = (k87) arrayList4.get(r8);
                                        byte b7 = k87Var4.c;
                                        byte b8 = currentPosition4.c;
                                        if (b7 != b8 || ((k87Var4.a == currentPosition4.a && k87Var4.b == currentPosition4.b && b7 == b8 && k87Var4.d == currentPosition4.d) || b7 != b8)) {
                                            r8++;
                                        } else {
                                            round4 = cn9.f(4.0f, (int) Math.ceil(max4 * k87Var4.f), round4);
                                        }
                                    }
                                }
                                rect.bottom = -round4;
                                break;
                            } else {
                                extraInsetHeight4 += (int) Math.ceil(r1[i4] * max4);
                                i4++;
                            }
                        }
                    }
                }
                break;
            case 11:
                vb9 vb9Var = (vb9) recyclerView.U(view);
                if (vb9Var == null) {
                    rect.left = ol.M(4.0f);
                    rect.right = ol.M(4.0f);
                    break;
                } else {
                    int b9 = vb9Var.b() % 4;
                    rect.left = b9 == 0 ? 0 : ol.M(4.0f);
                    rect.right = b9 != 3 ? ol.M(4.0f) : 0;
                    break;
                }
            case 12:
                vb9 vb9Var2 = (vb9) recyclerView.U(view);
                if (vb9Var2 == null) {
                    rect.left = ol.M(4.0f);
                    rect.right = ol.M(4.0f);
                    break;
                } else {
                    int b10 = vb9Var2.b() % 4;
                    rect.left = b10 == 0 ? 0 : ol.M(4.0f);
                    rect.right = b10 != 3 ? ol.M(4.0f) : 0;
                    break;
                }
            case 13:
                vb9 vb9Var3 = (vb9) recyclerView.U(view);
                if (vb9Var3 == null) {
                    rect.left = ol.M(4.0f);
                    rect.right = ol.M(4.0f);
                    break;
                } else if (vb9Var3.f == 5) {
                    int b11 = vb9Var3.b() % 4;
                    rect.left = b11 == 0 ? 0 : ol.M(4.0f);
                    rect.right = b11 != 3 ? ol.M(4.0f) : 0;
                    break;
                } else {
                    rect.right = 0;
                    rect.left = 0;
                    break;
                }
            case 14:
                rect.left = 0;
                rect.right = 0;
                rect.bottom = 0;
                rect.top = 0;
                break;
            case 15:
                int S2 = RecyclerView.S(view);
                rect.left = ol.M(12.0f);
                rect.top = 0;
                rect.bottom = 0;
                if (S2 == ld9Var.b() - 1) {
                    rect.right = ol.M(12.0f);
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, ld9Var);
                rect.top = 1;
                break;
        }
    }

    @Override // yc9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        Canvas canvas2;
        switch (this.a) {
            case 16:
                int width = recyclerView.getWidth();
                int childCount = recyclerView.getChildCount();
                int i = childCount - 1;
                int i2 = 0;
                while (i2 < i) {
                    View childAt = recyclerView.getChildAt(i2);
                    View childAt2 = i2 < childCount + (-2) ? recyclerView.getChildAt(i2 + 1) : null;
                    if (RecyclerView.S(childAt) < 0 || (childAt instanceof g95) || (childAt2 instanceof g95)) {
                        canvas2 = canvas;
                    } else {
                        float bottom = childAt.getBottom();
                        canvas2 = canvas;
                        canvas2.drawLine(of6.a0 ? 0.0f : ol.M(72.0f), bottom, width - (of6.a0 ? ol.M(72.0f) : 0), bottom, wtb.j0);
                    }
                    i2++;
                    canvas = canvas2;
                }
                break;
        }
    }
}

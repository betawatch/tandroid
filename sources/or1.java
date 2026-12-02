// default package

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class or1 extends ic9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ or1(byte b) {
        this.a = b;
    }

    @Override // ic9
    public final void d(Rect rect, View view, RecyclerView recyclerView, wc9 wc9Var) {
        yc2 yc2Var;
        u77 currentMessagesGroup;
        yc2 yc2Var2;
        u77 currentMessagesGroup2;
        yc2 yc2Var3;
        u77 currentMessagesGroup3;
        yc2 yc2Var4;
        u77 currentMessagesGroup4;
        switch (this.a) {
            case 0:
                rect.bottom = 0;
                if ((view instanceof yc2) && (currentMessagesGroup = (yc2Var = (yc2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList = currentMessagesGroup.e;
                    r77 currentPosition = yc2Var.getCurrentPosition();
                    if (currentPosition != null && currentPosition.m != null) {
                        Point point = gl.q;
                        float max = Math.max(point.x, point.y) * 0.5f;
                        int extraInsetHeight = yc2Var.getExtraInsetHeight();
                        int i = 0;
                        while (true) {
                            if (i >= currentPosition.m.length) {
                                int round = (Math.round(gl.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                int size = arrayList.size();
                                while (true) {
                                    if (r8 < size) {
                                        r77 r77Var = (r77) arrayList.get(r8);
                                        byte b = r77Var.c;
                                        byte b2 = currentPosition.c;
                                        if (b != b2 || ((r77Var.a == currentPosition.a && r77Var.b == currentPosition.b && b == b2 && r77Var.d == currentPosition.d) || b != b2)) {
                                            r8++;
                                        } else {
                                            round = nm9.f(4.0f, (int) Math.ceil(max * r77Var.f), round);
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
                        rect.left = gl.M(31.0f) + (-gl.M(85.0f));
                        break;
                    }
                } else {
                    rect.left = gl.M(31.0f) + (-gl.M(85.0f));
                    break;
                }
                break;
            case 2:
                rect.right = gl.M(2.0f);
                break;
            case 3:
                rect.right = gl.M(2.0f);
                break;
            case 4:
                super.d(rect, view, recyclerView, wc9Var);
                int S = RecyclerView.S(view);
                rect.left = gl.M(8.0f);
                if (S == wc9Var.b() - 1) {
                    rect.right = gl.M(10.0f);
                }
                if (S == 0) {
                    rect.left = gl.M(10.0f);
                    break;
                }
                break;
            case 5:
                int M = gl.M(4.0f);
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
                int M2 = gl.M(5.0f);
                rect.right = M2;
                rect.bottom = M2;
                break;
            case 7:
                rect.top = gl.M(6.0f);
                break;
            case 8:
                rect.bottom = 0;
                if ((view instanceof yc2) && (currentMessagesGroup2 = (yc2Var2 = (yc2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList2 = currentMessagesGroup2.e;
                    r77 currentPosition2 = yc2Var2.getCurrentPosition();
                    if (currentPosition2 != null && currentPosition2.m != null) {
                        Point point2 = gl.q;
                        float max2 = Math.max(point2.x, point2.y) * 0.5f;
                        int extraInsetHeight2 = yc2Var2.getExtraInsetHeight();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= currentPosition2.m.length) {
                                int round2 = (Math.round(gl.p * 7.0f) * (currentPosition2.d - currentPosition2.c)) + extraInsetHeight2;
                                int size2 = arrayList2.size();
                                while (true) {
                                    if (r8 < size2) {
                                        r77 r77Var2 = (r77) arrayList2.get(r8);
                                        byte b3 = r77Var2.c;
                                        byte b4 = currentPosition2.c;
                                        if (b3 != b4 || ((r77Var2.a == currentPosition2.a && r77Var2.b == currentPosition2.b && b3 == b4 && r77Var2.d == currentPosition2.d) || b3 != b4)) {
                                            r8++;
                                        } else {
                                            round2 = nm9.f(4.0f, (int) Math.ceil(max2 * r77Var2.f), round2);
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
                if ((view instanceof yc2) && (currentMessagesGroup3 = (yc2Var3 = (yc2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList3 = currentMessagesGroup3.e;
                    r77 currentPosition3 = yc2Var3.getCurrentPosition();
                    if (currentPosition3 != null && currentPosition3.m != null) {
                        Point point3 = gl.q;
                        float max3 = Math.max(point3.x, point3.y) * 0.5f;
                        int extraInsetHeight3 = yc2Var3.getExtraInsetHeight();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= currentPosition3.m.length) {
                                int round3 = (Math.round(gl.p * 7.0f) * (currentPosition3.d - currentPosition3.c)) + extraInsetHeight3;
                                int size3 = arrayList3.size();
                                while (true) {
                                    if (r8 < size3) {
                                        r77 r77Var3 = (r77) arrayList3.get(r8);
                                        byte b5 = r77Var3.c;
                                        byte b6 = currentPosition3.c;
                                        if (b5 != b6 || ((r77Var3.a == currentPosition3.a && r77Var3.b == currentPosition3.b && b5 == b6 && r77Var3.d == currentPosition3.d) || b5 != b6)) {
                                            r8++;
                                        } else {
                                            round3 = nm9.f(4.0f, (int) Math.ceil(max3 * r77Var3.f), round3);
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
                if ((view instanceof yc2) && (currentMessagesGroup4 = (yc2Var4 = (yc2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList4 = currentMessagesGroup4.e;
                    r77 currentPosition4 = yc2Var4.getCurrentPosition();
                    if (currentPosition4 != null && currentPosition4.m != null) {
                        Point point4 = gl.q;
                        float max4 = Math.max(point4.x, point4.y) * 0.5f;
                        int extraInsetHeight4 = yc2Var4.getExtraInsetHeight();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= currentPosition4.m.length) {
                                int round4 = (Math.round(gl.p * 7.0f) * (currentPosition4.d - currentPosition4.c)) + extraInsetHeight4;
                                int size4 = arrayList4.size();
                                while (true) {
                                    if (r8 < size4) {
                                        r77 r77Var4 = (r77) arrayList4.get(r8);
                                        byte b7 = r77Var4.c;
                                        byte b8 = currentPosition4.c;
                                        if (b7 != b8 || ((r77Var4.a == currentPosition4.a && r77Var4.b == currentPosition4.b && b7 == b8 && r77Var4.d == currentPosition4.d) || b7 != b8)) {
                                            r8++;
                                        } else {
                                            round4 = nm9.f(4.0f, (int) Math.ceil(max4 * r77Var4.f), round4);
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
                eb9 eb9Var = (eb9) recyclerView.U(view);
                if (eb9Var == null) {
                    rect.left = gl.M(4.0f);
                    rect.right = gl.M(4.0f);
                    break;
                } else {
                    int b9 = eb9Var.b() % 4;
                    rect.left = b9 == 0 ? 0 : gl.M(4.0f);
                    rect.right = b9 != 3 ? gl.M(4.0f) : 0;
                    break;
                }
            case 12:
                eb9 eb9Var2 = (eb9) recyclerView.U(view);
                if (eb9Var2 == null) {
                    rect.left = gl.M(4.0f);
                    rect.right = gl.M(4.0f);
                    break;
                } else {
                    int b10 = eb9Var2.b() % 4;
                    rect.left = b10 == 0 ? 0 : gl.M(4.0f);
                    rect.right = b10 != 3 ? gl.M(4.0f) : 0;
                    break;
                }
            case 13:
                eb9 eb9Var3 = (eb9) recyclerView.U(view);
                if (eb9Var3 == null) {
                    rect.left = gl.M(4.0f);
                    rect.right = gl.M(4.0f);
                    break;
                } else if (eb9Var3.f == 5) {
                    int b11 = eb9Var3.b() % 4;
                    rect.left = b11 == 0 ? 0 : gl.M(4.0f);
                    rect.right = b11 != 3 ? gl.M(4.0f) : 0;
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
                rect.left = gl.M(12.0f);
                rect.top = 0;
                rect.bottom = 0;
                if (S2 == wc9Var.b() - 1) {
                    rect.right = gl.M(12.0f);
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, wc9Var);
                rect.top = 1;
                break;
        }
    }

    @Override // ic9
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
                    if (RecyclerView.S(childAt) < 0 || (childAt instanceof m85) || (childAt2 instanceof m85)) {
                        canvas2 = canvas;
                    } else {
                        float bottom = childAt.getBottom();
                        canvas2 = canvas;
                        canvas2.drawLine(ue6.a0 ? 0.0f : gl.M(72.0f), bottom, width - (ue6.a0 ? gl.M(72.0f) : 0), bottom, etb.j0);
                    }
                    i2++;
                    canvas = canvas2;
                }
                break;
        }
    }
}

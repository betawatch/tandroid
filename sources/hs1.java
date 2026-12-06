// default package

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hs1 extends oe9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ hs1(byte b) {
        this.a = b;
    }

    @Override // oe9
    public final void d(Rect rect, View view, RecyclerView recyclerView, bf9 bf9Var) {
        qd2 qd2Var;
        f97 currentMessagesGroup;
        qd2 qd2Var2;
        f97 currentMessagesGroup2;
        qd2 qd2Var3;
        f97 currentMessagesGroup3;
        qd2 qd2Var4;
        f97 currentMessagesGroup4;
        switch (this.a) {
            case 0:
                rect.bottom = 0;
                if ((view instanceof qd2) && (currentMessagesGroup = (qd2Var = (qd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList = currentMessagesGroup.e;
                    c97 currentPosition = qd2Var.getCurrentPosition();
                    if (currentPosition != null && currentPosition.m != null) {
                        Point point = ul.q;
                        float max = Math.max(point.x, point.y) * 0.5f;
                        int extraInsetHeight = qd2Var.getExtraInsetHeight();
                        int i = 0;
                        while (true) {
                            if (i >= currentPosition.m.length) {
                                int round = (Math.round(ul.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                int size = arrayList.size();
                                while (true) {
                                    if (r8 < size) {
                                        c97 c97Var = (c97) arrayList.get(r8);
                                        byte b = c97Var.c;
                                        byte b2 = currentPosition.c;
                                        if (b != b2 || ((c97Var.a == currentPosition.a && c97Var.b == currentPosition.b && b == b2 && c97Var.d == currentPosition.d) || b != b2)) {
                                            r8++;
                                        } else {
                                            round = to9.f(4.0f, (int) Math.ceil(max * c97Var.f), round);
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
                        rect.left = ul.M(31.0f) + (-ul.M(85.0f));
                        break;
                    }
                } else {
                    rect.left = ul.M(31.0f) + (-ul.M(85.0f));
                    break;
                }
                break;
            case 2:
                rect.right = ul.M(2.0f);
                break;
            case 3:
                rect.right = ul.M(2.0f);
                break;
            case 4:
                super.d(rect, view, recyclerView, bf9Var);
                int S = RecyclerView.S(view);
                rect.left = ul.M(8.0f);
                if (S == bf9Var.b() - 1) {
                    rect.right = ul.M(10.0f);
                }
                if (S == 0) {
                    rect.left = ul.M(10.0f);
                    break;
                }
                break;
            case 5:
                int M = ul.M(4.0f);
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
                int M2 = ul.M(5.0f);
                rect.right = M2;
                rect.bottom = M2;
                break;
            case 7:
                rect.top = ul.M(6.0f);
                break;
            case 8:
                rect.bottom = 0;
                if ((view instanceof qd2) && (currentMessagesGroup2 = (qd2Var2 = (qd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList2 = currentMessagesGroup2.e;
                    c97 currentPosition2 = qd2Var2.getCurrentPosition();
                    if (currentPosition2 != null && currentPosition2.m != null) {
                        Point point2 = ul.q;
                        float max2 = Math.max(point2.x, point2.y) * 0.5f;
                        int extraInsetHeight2 = qd2Var2.getExtraInsetHeight();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= currentPosition2.m.length) {
                                int round2 = (Math.round(ul.p * 7.0f) * (currentPosition2.d - currentPosition2.c)) + extraInsetHeight2;
                                int size2 = arrayList2.size();
                                while (true) {
                                    if (r8 < size2) {
                                        c97 c97Var2 = (c97) arrayList2.get(r8);
                                        byte b3 = c97Var2.c;
                                        byte b4 = currentPosition2.c;
                                        if (b3 != b4 || ((c97Var2.a == currentPosition2.a && c97Var2.b == currentPosition2.b && b3 == b4 && c97Var2.d == currentPosition2.d) || b3 != b4)) {
                                            r8++;
                                        } else {
                                            round2 = to9.f(4.0f, (int) Math.ceil(max2 * c97Var2.f), round2);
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
                if ((view instanceof qd2) && (currentMessagesGroup3 = (qd2Var3 = (qd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList3 = currentMessagesGroup3.e;
                    c97 currentPosition3 = qd2Var3.getCurrentPosition();
                    if (currentPosition3 != null && currentPosition3.m != null) {
                        Point point3 = ul.q;
                        float max3 = Math.max(point3.x, point3.y) * 0.5f;
                        int extraInsetHeight3 = qd2Var3.getExtraInsetHeight();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= currentPosition3.m.length) {
                                int round3 = (Math.round(ul.p * 7.0f) * (currentPosition3.d - currentPosition3.c)) + extraInsetHeight3;
                                int size3 = arrayList3.size();
                                while (true) {
                                    if (r8 < size3) {
                                        c97 c97Var3 = (c97) arrayList3.get(r8);
                                        byte b5 = c97Var3.c;
                                        byte b6 = currentPosition3.c;
                                        if (b5 != b6 || ((c97Var3.a == currentPosition3.a && c97Var3.b == currentPosition3.b && b5 == b6 && c97Var3.d == currentPosition3.d) || b5 != b6)) {
                                            r8++;
                                        } else {
                                            round3 = to9.f(4.0f, (int) Math.ceil(max3 * c97Var3.f), round3);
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
                if ((view instanceof qd2) && (currentMessagesGroup4 = (qd2Var4 = (qd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList4 = currentMessagesGroup4.e;
                    c97 currentPosition4 = qd2Var4.getCurrentPosition();
                    if (currentPosition4 != null && currentPosition4.m != null) {
                        Point point4 = ul.q;
                        float max4 = Math.max(point4.x, point4.y) * 0.5f;
                        int extraInsetHeight4 = qd2Var4.getExtraInsetHeight();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= currentPosition4.m.length) {
                                int round4 = (Math.round(ul.p * 7.0f) * (currentPosition4.d - currentPosition4.c)) + extraInsetHeight4;
                                int size4 = arrayList4.size();
                                while (true) {
                                    if (r8 < size4) {
                                        c97 c97Var4 = (c97) arrayList4.get(r8);
                                        byte b7 = c97Var4.c;
                                        byte b8 = currentPosition4.c;
                                        if (b7 != b8 || ((c97Var4.a == currentPosition4.a && c97Var4.b == currentPosition4.b && b7 == b8 && c97Var4.d == currentPosition4.d) || b7 != b8)) {
                                            r8++;
                                        } else {
                                            round4 = to9.f(4.0f, (int) Math.ceil(max4 * c97Var4.f), round4);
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
                md9 md9Var = (md9) recyclerView.U(view);
                if (md9Var == null) {
                    rect.left = ul.M(4.0f);
                    rect.right = ul.M(4.0f);
                    break;
                } else {
                    int b9 = md9Var.b() % 4;
                    rect.left = b9 == 0 ? 0 : ul.M(4.0f);
                    rect.right = b9 != 3 ? ul.M(4.0f) : 0;
                    break;
                }
            case 12:
                md9 md9Var2 = (md9) recyclerView.U(view);
                if (md9Var2 == null) {
                    rect.left = ul.M(4.0f);
                    rect.right = ul.M(4.0f);
                    break;
                } else {
                    int b10 = md9Var2.b() % 4;
                    rect.left = b10 == 0 ? 0 : ul.M(4.0f);
                    rect.right = b10 != 3 ? ul.M(4.0f) : 0;
                    break;
                }
            case 13:
                md9 md9Var3 = (md9) recyclerView.U(view);
                if (md9Var3 == null) {
                    rect.left = ul.M(4.0f);
                    rect.right = ul.M(4.0f);
                    break;
                } else if (md9Var3.f == 5) {
                    int b11 = md9Var3.b() % 4;
                    rect.left = b11 == 0 ? 0 : ul.M(4.0f);
                    rect.right = b11 != 3 ? ul.M(4.0f) : 0;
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
                rect.left = ul.M(12.0f);
                rect.top = 0;
                rect.bottom = 0;
                if (S2 == bf9Var.b() - 1) {
                    rect.right = ul.M(12.0f);
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, bf9Var);
                rect.top = 1;
                break;
        }
    }

    @Override // oe9
    public final void e(Canvas canvas, RecyclerView recyclerView) {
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
                    if (RecyclerView.S(childAt) < 0 || (childAt instanceof w95) || (childAt2 instanceof w95)) {
                        canvas2 = canvas;
                    } else {
                        float bottom = childAt.getBottom();
                        canvas2 = canvas;
                        canvas2.drawLine(fg6.a0 ? 0.0f : ul.M(72.0f), bottom, width - (fg6.a0 ? ul.M(72.0f) : 0), bottom, svb.j0);
                    }
                    i2++;
                    canvas = canvas2;
                }
                break;
        }
    }
}

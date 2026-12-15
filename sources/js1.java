// default package

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class js1 extends rg9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ js1(byte b) {
        this.a = b;
    }

    @Override // rg9
    public final void d(Rect rect, View view, RecyclerView recyclerView, eh9 eh9Var) {
        yd2 yd2Var;
        ya7 currentMessagesGroup;
        yd2 yd2Var2;
        ya7 currentMessagesGroup2;
        yd2 yd2Var3;
        ya7 currentMessagesGroup3;
        yd2 yd2Var4;
        ya7 currentMessagesGroup4;
        switch (this.a) {
            case 0:
                rect.bottom = 0;
                if ((view instanceof yd2) && (currentMessagesGroup = (yd2Var = (yd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList = currentMessagesGroup.e;
                    va7 currentPosition = yd2Var.getCurrentPosition();
                    if (currentPosition != null && currentPosition.m != null) {
                        Point point = bm.q;
                        float max = Math.max(point.x, point.y) * 0.5f;
                        int extraInsetHeight = yd2Var.getExtraInsetHeight();
                        int i = 0;
                        while (true) {
                            if (i >= currentPosition.m.length) {
                                int round = (Math.round(bm.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                int size = arrayList.size();
                                while (true) {
                                    if (r8 < size) {
                                        va7 va7Var = (va7) arrayList.get(r8);
                                        byte b = va7Var.c;
                                        byte b2 = currentPosition.c;
                                        if (b != b2 || ((va7Var.a == currentPosition.a && va7Var.b == currentPosition.b && b == b2 && va7Var.d == currentPosition.d) || b != b2)) {
                                            r8++;
                                        } else {
                                            round = ss9.f(4.0f, (int) Math.ceil(max * va7Var.f), round);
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
                int U = RecyclerView.U(view);
                rect.setEmpty();
                if (U != 1) {
                    if (U == 2) {
                        rect.left = bm.M(31.0f) + (-bm.M(85.0f));
                        break;
                    }
                } else {
                    rect.left = bm.M(31.0f) + (-bm.M(85.0f));
                    break;
                }
                break;
            case 2:
                rect.right = bm.M(2.0f);
                break;
            case 3:
                rect.right = bm.M(2.0f);
                break;
            case 4:
                super.d(rect, view, recyclerView, eh9Var);
                int T = RecyclerView.T(view);
                rect.left = bm.M(8.0f);
                if (T == eh9Var.b() - 1) {
                    rect.right = bm.M(10.0f);
                }
                if (T == 0) {
                    rect.left = bm.M(10.0f);
                    break;
                }
                break;
            case 5:
                int M = bm.M(4.0f);
                rect.top = 0;
                rect.bottom = M;
                rect.right = M;
                rect.left = M;
                if (RecyclerView.T(view) % 3 != 2) {
                    rect.right = 0;
                    break;
                }
                break;
            case 6:
                int M2 = bm.M(5.0f);
                rect.right = M2;
                rect.bottom = M2;
                break;
            case 7:
                rect.top = bm.M(6.0f);
                break;
            case 8:
                rect.bottom = 0;
                if ((view instanceof yd2) && (currentMessagesGroup2 = (yd2Var2 = (yd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList2 = currentMessagesGroup2.e;
                    va7 currentPosition2 = yd2Var2.getCurrentPosition();
                    if (currentPosition2 != null && currentPosition2.m != null) {
                        Point point2 = bm.q;
                        float max2 = Math.max(point2.x, point2.y) * 0.5f;
                        int extraInsetHeight2 = yd2Var2.getExtraInsetHeight();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= currentPosition2.m.length) {
                                int round2 = (Math.round(bm.p * 7.0f) * (currentPosition2.d - currentPosition2.c)) + extraInsetHeight2;
                                int size2 = arrayList2.size();
                                while (true) {
                                    if (r8 < size2) {
                                        va7 va7Var2 = (va7) arrayList2.get(r8);
                                        byte b3 = va7Var2.c;
                                        byte b4 = currentPosition2.c;
                                        if (b3 != b4 || ((va7Var2.a == currentPosition2.a && va7Var2.b == currentPosition2.b && b3 == b4 && va7Var2.d == currentPosition2.d) || b3 != b4)) {
                                            r8++;
                                        } else {
                                            round2 = ss9.f(4.0f, (int) Math.ceil(max2 * va7Var2.f), round2);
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
                if ((view instanceof yd2) && (currentMessagesGroup3 = (yd2Var3 = (yd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList3 = currentMessagesGroup3.e;
                    va7 currentPosition3 = yd2Var3.getCurrentPosition();
                    if (currentPosition3 != null && currentPosition3.m != null) {
                        Point point3 = bm.q;
                        float max3 = Math.max(point3.x, point3.y) * 0.5f;
                        int extraInsetHeight3 = yd2Var3.getExtraInsetHeight();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= currentPosition3.m.length) {
                                int round3 = (Math.round(bm.p * 7.0f) * (currentPosition3.d - currentPosition3.c)) + extraInsetHeight3;
                                int size3 = arrayList3.size();
                                while (true) {
                                    if (r8 < size3) {
                                        va7 va7Var3 = (va7) arrayList3.get(r8);
                                        byte b5 = va7Var3.c;
                                        byte b6 = currentPosition3.c;
                                        if (b5 != b6 || ((va7Var3.a == currentPosition3.a && va7Var3.b == currentPosition3.b && b5 == b6 && va7Var3.d == currentPosition3.d) || b5 != b6)) {
                                            r8++;
                                        } else {
                                            round3 = ss9.f(4.0f, (int) Math.ceil(max3 * va7Var3.f), round3);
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
                if ((view instanceof yd2) && (currentMessagesGroup4 = (yd2Var4 = (yd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList4 = currentMessagesGroup4.e;
                    va7 currentPosition4 = yd2Var4.getCurrentPosition();
                    if (currentPosition4 != null && currentPosition4.m != null) {
                        Point point4 = bm.q;
                        float max4 = Math.max(point4.x, point4.y) * 0.5f;
                        int extraInsetHeight4 = yd2Var4.getExtraInsetHeight();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= currentPosition4.m.length) {
                                int round4 = (Math.round(bm.p * 7.0f) * (currentPosition4.d - currentPosition4.c)) + extraInsetHeight4;
                                int size4 = arrayList4.size();
                                while (true) {
                                    if (r8 < size4) {
                                        va7 va7Var4 = (va7) arrayList4.get(r8);
                                        byte b7 = va7Var4.c;
                                        byte b8 = currentPosition4.c;
                                        if (b7 != b8 || ((va7Var4.a == currentPosition4.a && va7Var4.b == currentPosition4.b && b7 == b8 && va7Var4.d == currentPosition4.d) || b7 != b8)) {
                                            r8++;
                                        } else {
                                            round4 = ss9.f(4.0f, (int) Math.ceil(max4 * va7Var4.f), round4);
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
                if (view.getLayoutParams() instanceof cc5) {
                    cc5 cc5Var = (cc5) view.getLayoutParams();
                    if (cc5Var.f == 1) {
                        int M3 = bm.M(2.3400002f);
                        int i5 = cc5Var.e;
                        rect.left = (i5 * M3) / 3;
                        rect.right = M3 - (((i5 + 1) * M3) / 3);
                        break;
                    }
                }
                break;
            case 12:
                qf9 qf9Var = (qf9) recyclerView.V(view);
                if (qf9Var == null) {
                    rect.left = bm.M(4.0f);
                    rect.right = bm.M(4.0f);
                    break;
                } else {
                    int b9 = qf9Var.b() % 4;
                    rect.left = b9 == 0 ? 0 : bm.M(4.0f);
                    rect.right = b9 != 3 ? bm.M(4.0f) : 0;
                    break;
                }
            case 13:
                qf9 qf9Var2 = (qf9) recyclerView.V(view);
                if (qf9Var2 == null) {
                    rect.left = bm.M(4.0f);
                    rect.right = bm.M(4.0f);
                    break;
                } else {
                    int b10 = qf9Var2.b() % 4;
                    rect.left = b10 == 0 ? 0 : bm.M(4.0f);
                    rect.right = b10 != 3 ? bm.M(4.0f) : 0;
                    break;
                }
            case 14:
                qf9 qf9Var3 = (qf9) recyclerView.V(view);
                if (qf9Var3 == null) {
                    rect.left = bm.M(4.0f);
                    rect.right = bm.M(4.0f);
                    break;
                } else if (qf9Var3.f == 5) {
                    int b11 = qf9Var3.b() % 4;
                    rect.left = b11 == 0 ? 0 : bm.M(4.0f);
                    rect.right = b11 != 3 ? bm.M(4.0f) : 0;
                    break;
                } else {
                    rect.right = 0;
                    rect.left = 0;
                    break;
                }
            case 15:
                rect.left = 0;
                rect.right = 0;
                rect.bottom = 0;
                rect.top = 0;
                break;
            case 16:
                int T2 = RecyclerView.T(view);
                rect.left = bm.M(12.0f);
                rect.top = 0;
                rect.bottom = 0;
                if (T2 == eh9Var.b() - 1) {
                    rect.right = bm.M(12.0f);
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, eh9Var);
                rect.top = 1;
                break;
        }
    }

    @Override // rg9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        Canvas canvas2;
        switch (this.a) {
            case 17:
                int width = recyclerView.getWidth();
                int childCount = recyclerView.getChildCount();
                int i = childCount - 1;
                int i2 = 0;
                while (i2 < i) {
                    View childAt = recyclerView.getChildAt(i2);
                    View childAt2 = i2 < childCount + (-2) ? recyclerView.getChildAt(i2 + 1) : null;
                    if (RecyclerView.T(childAt) < 0 || (childAt instanceof yb5) || (childAt2 instanceof yb5)) {
                        canvas2 = canvas;
                    } else {
                        float bottom = childAt.getBottom();
                        canvas2 = canvas;
                        canvas2.drawLine(ki6.a0 ? 0.0f : bm.M(72.0f), bottom, width - (ki6.a0 ? bm.M(72.0f) : 0), bottom, gyb.h0);
                    }
                    i2++;
                    canvas = canvas2;
                }
                break;
        }
    }
}

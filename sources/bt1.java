// default package

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bt1 extends mn9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ bt1(byte b) {
        this.a = b;
    }

    @Override // mn9
    public final void d(Rect rect, View view, RecyclerView recyclerView, zn9 zn9Var) {
        bf2 bf2Var;
        pg7 currentMessagesGroup;
        bf2 bf2Var2;
        pg7 currentMessagesGroup2;
        bf2 bf2Var3;
        pg7 currentMessagesGroup3;
        bf2 bf2Var4;
        pg7 currentMessagesGroup4;
        switch (this.a) {
            case 0:
                rect.bottom = 0;
                if ((view instanceof bf2) && (currentMessagesGroup = (bf2Var = (bf2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList = currentMessagesGroup.e;
                    mg7 currentPosition = bf2Var.getCurrentPosition();
                    if (currentPosition != null && currentPosition.m != null) {
                        Point point = cm.q;
                        float max = Math.max(point.x, point.y) * 0.5f;
                        int extraInsetHeight = bf2Var.getExtraInsetHeight();
                        int i = 0;
                        while (true) {
                            if (i >= currentPosition.m.length) {
                                int round = (Math.round(cm.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                int size = arrayList.size();
                                while (true) {
                                    if (r8 < size) {
                                        mg7 mg7Var = (mg7) arrayList.get(r8);
                                        byte b = mg7Var.c;
                                        byte b2 = currentPosition.c;
                                        if (b != b2 || ((mg7Var.a == currentPosition.a && mg7Var.b == currentPosition.b && b == b2 && mg7Var.d == currentPosition.d) || b != b2)) {
                                            r8++;
                                        } else {
                                            round = le9.g(4.0f, (int) Math.ceil(max * mg7Var.f), round);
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
                int V = RecyclerView.V(view);
                rect.setEmpty();
                if (V != 1) {
                    if (V == 2) {
                        rect.left = cm.M(31.0f) + (-cm.M(85.0f));
                        break;
                    }
                } else {
                    rect.left = cm.M(31.0f) + (-cm.M(85.0f));
                    break;
                }
                break;
            case 2:
                rect.right = cm.M(2.0f);
                break;
            case 3:
                rect.right = cm.M(2.0f);
                break;
            case 4:
                super.d(rect, view, recyclerView, zn9Var);
                int U = RecyclerView.U(view);
                rect.left = cm.M(8.0f);
                if (U == zn9Var.b() - 1) {
                    rect.right = cm.M(10.0f);
                }
                if (U == 0) {
                    rect.left = cm.M(10.0f);
                    break;
                }
                break;
            case 5:
                int M = cm.M(4.0f);
                rect.top = 0;
                rect.bottom = M;
                rect.right = M;
                rect.left = M;
                if (RecyclerView.U(view) % 3 != 2) {
                    rect.right = 0;
                    break;
                }
                break;
            case 6:
                int M2 = cm.M(5.0f);
                rect.right = M2;
                rect.bottom = M2;
                break;
            case 7:
                rect.top = cm.M(6.0f);
                break;
            case 8:
                rect.bottom = 0;
                if ((view instanceof bf2) && (currentMessagesGroup2 = (bf2Var2 = (bf2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList2 = currentMessagesGroup2.e;
                    mg7 currentPosition2 = bf2Var2.getCurrentPosition();
                    if (currentPosition2 != null && currentPosition2.m != null) {
                        Point point2 = cm.q;
                        float max2 = Math.max(point2.x, point2.y) * 0.5f;
                        int extraInsetHeight2 = bf2Var2.getExtraInsetHeight();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= currentPosition2.m.length) {
                                int round2 = (Math.round(cm.p * 7.0f) * (currentPosition2.d - currentPosition2.c)) + extraInsetHeight2;
                                int size2 = arrayList2.size();
                                while (true) {
                                    if (r8 < size2) {
                                        mg7 mg7Var2 = (mg7) arrayList2.get(r8);
                                        byte b3 = mg7Var2.c;
                                        byte b4 = currentPosition2.c;
                                        if (b3 != b4 || ((mg7Var2.a == currentPosition2.a && mg7Var2.b == currentPosition2.b && b3 == b4 && mg7Var2.d == currentPosition2.d) || b3 != b4)) {
                                            r8++;
                                        } else {
                                            round2 = le9.g(4.0f, (int) Math.ceil(max2 * mg7Var2.f), round2);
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
                if ((view instanceof bf2) && (currentMessagesGroup3 = (bf2Var3 = (bf2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList3 = currentMessagesGroup3.e;
                    mg7 currentPosition3 = bf2Var3.getCurrentPosition();
                    if (currentPosition3 != null && currentPosition3.m != null) {
                        Point point3 = cm.q;
                        float max3 = Math.max(point3.x, point3.y) * 0.5f;
                        int extraInsetHeight3 = bf2Var3.getExtraInsetHeight();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= currentPosition3.m.length) {
                                int round3 = (Math.round(cm.p * 7.0f) * (currentPosition3.d - currentPosition3.c)) + extraInsetHeight3;
                                int size3 = arrayList3.size();
                                while (true) {
                                    if (r8 < size3) {
                                        mg7 mg7Var3 = (mg7) arrayList3.get(r8);
                                        byte b5 = mg7Var3.c;
                                        byte b6 = currentPosition3.c;
                                        if (b5 != b6 || ((mg7Var3.a == currentPosition3.a && mg7Var3.b == currentPosition3.b && b5 == b6 && mg7Var3.d == currentPosition3.d) || b5 != b6)) {
                                            r8++;
                                        } else {
                                            round3 = le9.g(4.0f, (int) Math.ceil(max3 * mg7Var3.f), round3);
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
                if ((view instanceof bf2) && (currentMessagesGroup4 = (bf2Var4 = (bf2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList4 = currentMessagesGroup4.e;
                    mg7 currentPosition4 = bf2Var4.getCurrentPosition();
                    if (currentPosition4 != null && currentPosition4.m != null) {
                        Point point4 = cm.q;
                        float max4 = Math.max(point4.x, point4.y) * 0.5f;
                        int extraInsetHeight4 = bf2Var4.getExtraInsetHeight();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= currentPosition4.m.length) {
                                int round4 = (Math.round(cm.p * 7.0f) * (currentPosition4.d - currentPosition4.c)) + extraInsetHeight4;
                                int size4 = arrayList4.size();
                                while (true) {
                                    if (r8 < size4) {
                                        mg7 mg7Var4 = (mg7) arrayList4.get(r8);
                                        byte b7 = mg7Var4.c;
                                        byte b8 = currentPosition4.c;
                                        if (b7 != b8 || ((mg7Var4.a == currentPosition4.a && mg7Var4.b == currentPosition4.b && b7 == b8 && mg7Var4.d == currentPosition4.d) || b7 != b8)) {
                                            r8++;
                                        } else {
                                            round4 = le9.g(4.0f, (int) Math.ceil(max4 * mg7Var4.f), round4);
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
                if (view.getLayoutParams() instanceof sg5) {
                    sg5 sg5Var = (sg5) view.getLayoutParams();
                    if (sg5Var.f == 1) {
                        int M3 = cm.M(2.3400002f);
                        int i5 = sg5Var.e;
                        rect.left = (i5 * M3) / 3;
                        rect.right = M3 - (((i5 + 1) * M3) / 3);
                        break;
                    }
                }
                break;
            case 12:
                lm9 lm9Var = (lm9) recyclerView.W(view);
                if (lm9Var == null) {
                    rect.left = cm.M(4.0f);
                    rect.right = cm.M(4.0f);
                    break;
                } else {
                    int b9 = lm9Var.b() % 4;
                    rect.left = b9 == 0 ? 0 : cm.M(4.0f);
                    rect.right = b9 != 3 ? cm.M(4.0f) : 0;
                    break;
                }
            case 13:
                lm9 lm9Var2 = (lm9) recyclerView.W(view);
                if (lm9Var2 == null) {
                    rect.left = cm.M(4.0f);
                    rect.right = cm.M(4.0f);
                    break;
                } else {
                    int b10 = lm9Var2.b() % 4;
                    rect.left = b10 == 0 ? 0 : cm.M(4.0f);
                    rect.right = b10 != 3 ? cm.M(4.0f) : 0;
                    break;
                }
            case 14:
                lm9 lm9Var3 = (lm9) recyclerView.W(view);
                if (lm9Var3 == null) {
                    rect.left = cm.M(4.0f);
                    rect.right = cm.M(4.0f);
                    break;
                } else if (lm9Var3.f == 5) {
                    int b11 = lm9Var3.b() % 4;
                    rect.left = b11 == 0 ? 0 : cm.M(4.0f);
                    rect.right = b11 != 3 ? cm.M(4.0f) : 0;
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
                int U2 = RecyclerView.U(view);
                rect.left = cm.M(12.0f);
                rect.top = 0;
                rect.bottom = 0;
                if (U2 == zn9Var.b() - 1) {
                    rect.right = cm.M(12.0f);
                    break;
                }
                break;
            case 17:
                if (RecyclerView.U(view) == 0) {
                    rect.top = cm.M(4.0f) + rect.top;
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, zn9Var);
                rect.top = 1;
                break;
        }
    }

    @Override // mn9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        Canvas canvas2;
        switch (this.a) {
            case 18:
                int width = recyclerView.getWidth();
                int childCount = recyclerView.getChildCount();
                int i = childCount - 1;
                int i2 = 0;
                while (i2 < i) {
                    View childAt = recyclerView.getChildAt(i2);
                    View childAt2 = i2 < childCount + (-2) ? recyclerView.getChildAt(i2 + 1) : null;
                    if (RecyclerView.U(childAt) < 0 || (childAt instanceof og5) || (childAt2 instanceof og5)) {
                        canvas2 = canvas;
                    } else {
                        float bottom = childAt.getBottom();
                        canvas2 = canvas;
                        canvas2.drawLine(on6.a0 ? 0.0f : cm.M(72.0f), bottom, width - (on6.a0 ? cm.M(72.0f) : 0), bottom, j6c.h0);
                    }
                    i2++;
                    canvas = canvas2;
                }
                break;
        }
    }
}

// default package

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class uj3 extends mh9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ uj3(byte b) {
        this.a = b;
    }

    @Override // mh9
    public final void d(Rect rect, View view, RecyclerView recyclerView, zh9 zh9Var) {
        pd2 pd2Var;
        xb7 currentMessagesGroup;
        pd2 pd2Var2;
        xb7 currentMessagesGroup2;
        pd2 pd2Var3;
        xb7 currentMessagesGroup3;
        switch (this.a) {
            case 0:
                int V = RecyclerView.V(view);
                rect.setEmpty();
                if (V != 1) {
                    if (V == 2) {
                        rect.left = nm.M(31.0f) + (-nm.M(85.0f));
                        break;
                    }
                } else {
                    rect.left = nm.M(31.0f) + (-nm.M(85.0f));
                    break;
                }
                break;
            case 1:
                rect.right = nm.M(2.0f);
                break;
            case 2:
                rect.right = nm.M(2.0f);
                break;
            case 3:
                super.d(rect, view, recyclerView, zh9Var);
                int U = RecyclerView.U(view);
                rect.left = nm.M(8.0f);
                if (U == zh9Var.b() - 1) {
                    rect.right = nm.M(10.0f);
                }
                if (U == 0) {
                    rect.left = nm.M(10.0f);
                    break;
                }
                break;
            case 4:
                int M = nm.M(4.0f);
                rect.top = 0;
                rect.bottom = M;
                rect.right = M;
                rect.left = M;
                if (RecyclerView.U(view) % 3 != 2) {
                    rect.right = 0;
                    break;
                }
                break;
            case 5:
                int M2 = nm.M(5.0f);
                rect.right = M2;
                rect.bottom = M2;
                break;
            case 6:
                RecyclerView.U(view);
                if (!og5.t5) {
                    rect.set(nm.M(4.0f), 0, nm.M(4.0f), 0);
                    break;
                } else {
                    rect.set(0, nm.M(4.0f), 0, nm.M(4.0f));
                    break;
                }
            case 7:
                rect.top = nm.M(6.0f);
                break;
            case 8:
                rect.bottom = 0;
                if ((view instanceof pd2) && (currentMessagesGroup = (pd2Var = (pd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList = currentMessagesGroup.e;
                    ub7 currentPosition = pd2Var.getCurrentPosition();
                    if (currentPosition != null && currentPosition.m != null) {
                        Point point = nm.q;
                        float max = Math.max(point.x, point.y) * 0.5f;
                        int extraInsetHeight = pd2Var.getExtraInsetHeight();
                        int i = 0;
                        while (true) {
                            if (i >= currentPosition.m.length) {
                                int round = (Math.round(nm.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                int size = arrayList.size();
                                while (true) {
                                    if (r8 < size) {
                                        ub7 ub7Var = (ub7) arrayList.get(r8);
                                        byte b = ub7Var.c;
                                        byte b2 = currentPosition.c;
                                        if (b != b2 || ((ub7Var.a == currentPosition.a && ub7Var.b == currentPosition.b && b == b2 && ub7Var.d == currentPosition.d) || b != b2)) {
                                            r8++;
                                        } else {
                                            round = y69.f(4.0f, (int) Math.ceil(max * ub7Var.f), round);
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
            case 9:
                rect.bottom = 0;
                if ((view instanceof pd2) && (currentMessagesGroup2 = (pd2Var2 = (pd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList2 = currentMessagesGroup2.e;
                    ub7 currentPosition2 = pd2Var2.getCurrentPosition();
                    if (currentPosition2 != null && currentPosition2.m != null) {
                        Point point2 = nm.q;
                        float max2 = Math.max(point2.x, point2.y) * 0.5f;
                        int extraInsetHeight2 = pd2Var2.getExtraInsetHeight();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= currentPosition2.m.length) {
                                int round2 = (Math.round(nm.p * 7.0f) * (currentPosition2.d - currentPosition2.c)) + extraInsetHeight2;
                                int size2 = arrayList2.size();
                                while (true) {
                                    if (r8 < size2) {
                                        ub7 ub7Var2 = (ub7) arrayList2.get(r8);
                                        byte b3 = ub7Var2.c;
                                        byte b4 = currentPosition2.c;
                                        if (b3 != b4 || ((ub7Var2.a == currentPosition2.a && ub7Var2.b == currentPosition2.b && b3 == b4 && ub7Var2.d == currentPosition2.d) || b3 != b4)) {
                                            r8++;
                                        } else {
                                            round2 = y69.f(4.0f, (int) Math.ceil(max2 * ub7Var2.f), round2);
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
            case 10:
                rect.bottom = 0;
                if ((view instanceof pd2) && (currentMessagesGroup3 = (pd2Var3 = (pd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList3 = currentMessagesGroup3.e;
                    ub7 currentPosition3 = pd2Var3.getCurrentPosition();
                    if (currentPosition3 != null && currentPosition3.m != null) {
                        Point point3 = nm.q;
                        float max3 = Math.max(point3.x, point3.y) * 0.5f;
                        int extraInsetHeight3 = pd2Var3.getExtraInsetHeight();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= currentPosition3.m.length) {
                                int round3 = (Math.round(nm.p * 7.0f) * (currentPosition3.d - currentPosition3.c)) + extraInsetHeight3;
                                int size3 = arrayList3.size();
                                while (true) {
                                    if (r8 < size3) {
                                        ub7 ub7Var3 = (ub7) arrayList3.get(r8);
                                        byte b5 = ub7Var3.c;
                                        byte b6 = currentPosition3.c;
                                        if (b5 != b6 || ((ub7Var3.a == currentPosition3.a && ub7Var3.b == currentPosition3.b && b5 == b6 && ub7Var3.d == currentPosition3.d) || b5 != b6)) {
                                            r8++;
                                        } else {
                                            round3 = y69.f(4.0f, (int) Math.ceil(max3 * ub7Var3.f), round3);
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
            case 11:
                if (view.getLayoutParams() instanceof od5) {
                    od5 od5Var = (od5) view.getLayoutParams();
                    if (od5Var.f == 1) {
                        int M3 = nm.M(2.3400002f);
                        int i4 = od5Var.e;
                        rect.left = (i4 * M3) / 3;
                        rect.right = M3 - (((i4 + 1) * M3) / 3);
                        break;
                    }
                }
                break;
            case 12:
                mg9 mg9Var = (mg9) recyclerView.W(view);
                if (mg9Var == null) {
                    rect.left = nm.M(4.0f);
                    rect.right = nm.M(4.0f);
                    break;
                } else {
                    int b7 = mg9Var.b() % 4;
                    rect.left = b7 == 0 ? 0 : nm.M(4.0f);
                    rect.right = b7 != 3 ? nm.M(4.0f) : 0;
                    break;
                }
            case 13:
                mg9 mg9Var2 = (mg9) recyclerView.W(view);
                if (mg9Var2 == null) {
                    rect.left = nm.M(4.0f);
                    rect.right = nm.M(4.0f);
                    break;
                } else {
                    int b8 = mg9Var2.b() % 4;
                    rect.left = b8 == 0 ? 0 : nm.M(4.0f);
                    rect.right = b8 != 3 ? nm.M(4.0f) : 0;
                    break;
                }
            case 14:
                mg9 mg9Var3 = (mg9) recyclerView.W(view);
                if (mg9Var3 == null) {
                    rect.left = nm.M(4.0f);
                    rect.right = nm.M(4.0f);
                    break;
                } else if (mg9Var3.f == 5) {
                    int b9 = mg9Var3.b() % 4;
                    rect.left = b9 == 0 ? 0 : nm.M(4.0f);
                    rect.right = b9 != 3 ? nm.M(4.0f) : 0;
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
                rect.left = nm.M(12.0f);
                rect.top = 0;
                rect.bottom = 0;
                if (U2 == zh9Var.b() - 1) {
                    rect.right = nm.M(12.0f);
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, zh9Var);
                rect.top = 1;
                break;
        }
    }

    @Override // mh9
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
                    if (RecyclerView.U(childAt) < 0 || (childAt instanceof kd5) || (childAt2 instanceof kd5)) {
                        canvas2 = canvas;
                    } else {
                        float bottom = childAt.getBottom();
                        canvas2 = canvas;
                        canvas2.drawLine(fj6.a0 ? 0.0f : nm.M(72.0f), bottom, width - (fj6.a0 ? nm.M(72.0f) : 0), bottom, yle.h0);
                    }
                    i2++;
                    canvas = canvas2;
                }
                break;
        }
    }
}

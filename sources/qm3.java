// default package

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qm3 extends ao9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ qm3(byte b) {
        this.a = b;
    }

    @Override // ao9
    public final void d(Rect rect, View view, RecyclerView recyclerView, no9 no9Var) {
        vf2 vf2Var;
        ch7 currentMessagesGroup;
        vf2 vf2Var2;
        ch7 currentMessagesGroup2;
        vf2 vf2Var3;
        ch7 currentMessagesGroup3;
        switch (this.a) {
            case 0:
                int V = RecyclerView.V(view);
                rect.setEmpty();
                if (V != 1) {
                    if (V == 2) {
                        rect.left = an.M(31.0f) + (-an.M(85.0f));
                        break;
                    }
                } else {
                    rect.left = an.M(31.0f) + (-an.M(85.0f));
                    break;
                }
                break;
            case 1:
                rect.right = an.M(2.0f);
                break;
            case 2:
                rect.right = an.M(2.0f);
                break;
            case 3:
                super.d(rect, view, recyclerView, no9Var);
                int U = RecyclerView.U(view);
                rect.left = an.M(8.0f);
                if (U == no9Var.b() - 1) {
                    rect.right = an.M(10.0f);
                }
                if (U == 0) {
                    rect.left = an.M(10.0f);
                    break;
                }
                break;
            case 4:
                int M = an.M(4.0f);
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
                int M2 = an.M(5.0f);
                rect.right = M2;
                rect.bottom = M2;
                break;
            case 6:
                rect.top = an.M(6.0f);
                break;
            case 7:
                rect.bottom = 0;
                if ((view instanceof vf2) && (currentMessagesGroup = (vf2Var = (vf2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList = currentMessagesGroup.e;
                    zg7 currentPosition = vf2Var.getCurrentPosition();
                    if (currentPosition != null && currentPosition.m != null) {
                        Point point = an.q;
                        float max = Math.max(point.x, point.y) * 0.5f;
                        int extraInsetHeight = vf2Var.getExtraInsetHeight();
                        int i = 0;
                        while (true) {
                            if (i >= currentPosition.m.length) {
                                int round = (Math.round(an.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                int size = arrayList.size();
                                while (true) {
                                    if (r8 < size) {
                                        zg7 zg7Var = (zg7) arrayList.get(r8);
                                        byte b = zg7Var.c;
                                        byte b2 = currentPosition.c;
                                        if (b != b2 || ((zg7Var.a == currentPosition.a && zg7Var.b == currentPosition.b && b == b2 && zg7Var.d == currentPosition.d) || b != b2)) {
                                            r8++;
                                        } else {
                                            round = dd9.f(4.0f, (int) Math.ceil(max * zg7Var.f), round);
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
            case 8:
                rect.bottom = 0;
                if ((view instanceof vf2) && (currentMessagesGroup2 = (vf2Var2 = (vf2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList2 = currentMessagesGroup2.e;
                    zg7 currentPosition2 = vf2Var2.getCurrentPosition();
                    if (currentPosition2 != null && currentPosition2.m != null) {
                        Point point2 = an.q;
                        float max2 = Math.max(point2.x, point2.y) * 0.5f;
                        int extraInsetHeight2 = vf2Var2.getExtraInsetHeight();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= currentPosition2.m.length) {
                                int round2 = (Math.round(an.p * 7.0f) * (currentPosition2.d - currentPosition2.c)) + extraInsetHeight2;
                                int size2 = arrayList2.size();
                                while (true) {
                                    if (r8 < size2) {
                                        zg7 zg7Var2 = (zg7) arrayList2.get(r8);
                                        byte b3 = zg7Var2.c;
                                        byte b4 = currentPosition2.c;
                                        if (b3 != b4 || ((zg7Var2.a == currentPosition2.a && zg7Var2.b == currentPosition2.b && b3 == b4 && zg7Var2.d == currentPosition2.d) || b3 != b4)) {
                                            r8++;
                                        } else {
                                            round2 = dd9.f(4.0f, (int) Math.ceil(max2 * zg7Var2.f), round2);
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
                if ((view instanceof vf2) && (currentMessagesGroup3 = (vf2Var3 = (vf2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList3 = currentMessagesGroup3.e;
                    zg7 currentPosition3 = vf2Var3.getCurrentPosition();
                    if (currentPosition3 != null && currentPosition3.m != null) {
                        Point point3 = an.q;
                        float max3 = Math.max(point3.x, point3.y) * 0.5f;
                        int extraInsetHeight3 = vf2Var3.getExtraInsetHeight();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= currentPosition3.m.length) {
                                int round3 = (Math.round(an.p * 7.0f) * (currentPosition3.d - currentPosition3.c)) + extraInsetHeight3;
                                int size3 = arrayList3.size();
                                while (true) {
                                    if (r8 < size3) {
                                        zg7 zg7Var3 = (zg7) arrayList3.get(r8);
                                        byte b5 = zg7Var3.c;
                                        byte b6 = currentPosition3.c;
                                        if (b5 != b6 || ((zg7Var3.a == currentPosition3.a && zg7Var3.b == currentPosition3.b && b5 == b6 && zg7Var3.d == currentPosition3.d) || b5 != b6)) {
                                            r8++;
                                        } else {
                                            round3 = dd9.f(4.0f, (int) Math.ceil(max3 * zg7Var3.f), round3);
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
                if (view.getLayoutParams() instanceof oh5) {
                    oh5 oh5Var = (oh5) view.getLayoutParams();
                    if (oh5Var.f == 1) {
                        int M3 = an.M(2.3400002f);
                        int i4 = oh5Var.e;
                        rect.left = (i4 * M3) / 3;
                        rect.right = M3 - (((i4 + 1) * M3) / 3);
                        break;
                    }
                }
                break;
            case 11:
                zm9 zm9Var = (zm9) recyclerView.W(view);
                if (zm9Var == null) {
                    rect.left = an.M(4.0f);
                    rect.right = an.M(4.0f);
                    break;
                } else {
                    int b7 = zm9Var.b() % 4;
                    rect.left = b7 == 0 ? 0 : an.M(4.0f);
                    rect.right = b7 != 3 ? an.M(4.0f) : 0;
                    break;
                }
            case 12:
                zm9 zm9Var2 = (zm9) recyclerView.W(view);
                if (zm9Var2 == null) {
                    rect.left = an.M(4.0f);
                    rect.right = an.M(4.0f);
                    break;
                } else {
                    int b8 = zm9Var2.b() % 4;
                    rect.left = b8 == 0 ? 0 : an.M(4.0f);
                    rect.right = b8 != 3 ? an.M(4.0f) : 0;
                    break;
                }
            case 13:
                zm9 zm9Var3 = (zm9) recyclerView.W(view);
                if (zm9Var3 == null) {
                    rect.left = an.M(4.0f);
                    rect.right = an.M(4.0f);
                    break;
                } else if (zm9Var3.f == 5) {
                    int b9 = zm9Var3.b() % 4;
                    rect.left = b9 == 0 ? 0 : an.M(4.0f);
                    rect.right = b9 != 3 ? an.M(4.0f) : 0;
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
                int U2 = RecyclerView.U(view);
                rect.left = an.M(12.0f);
                rect.top = 0;
                rect.bottom = 0;
                if (U2 == no9Var.b() - 1) {
                    rect.right = an.M(12.0f);
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, no9Var);
                rect.top = 1;
                break;
        }
    }

    @Override // ao9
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
                    if (RecyclerView.U(childAt) < 0 || (childAt instanceof kh5) || (childAt2 instanceof kh5)) {
                        canvas2 = canvas;
                    } else {
                        float bottom = childAt.getBottom();
                        canvas2 = canvas;
                        canvas2.drawLine(oo6.a0 ? 0.0f : an.M(72.0f), bottom, width - (oo6.a0 ? an.M(72.0f) : 0), bottom, fqd.h0);
                    }
                    i2++;
                    canvas = canvas2;
                }
                break;
        }
    }
}

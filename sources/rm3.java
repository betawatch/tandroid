// default package

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rm3 extends zo9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ rm3(byte b) {
        this.a = b;
    }

    @Override // zo9
    public final void d(Rect rect, View view, RecyclerView recyclerView, mp9 mp9Var) {
        wf2 wf2Var;
        qh7 currentMessagesGroup;
        wf2 wf2Var2;
        qh7 currentMessagesGroup2;
        wf2 wf2Var3;
        qh7 currentMessagesGroup3;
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
                super.d(rect, view, recyclerView, mp9Var);
                int U = RecyclerView.U(view);
                rect.left = an.M(8.0f);
                if (U == mp9Var.b() - 1) {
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
                if ((view instanceof wf2) && (currentMessagesGroup = (wf2Var = (wf2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList = currentMessagesGroup.e;
                    nh7 currentPosition = wf2Var.getCurrentPosition();
                    if (currentPosition != null && currentPosition.m != null) {
                        Point point = an.q;
                        float max = Math.max(point.x, point.y) * 0.5f;
                        int extraInsetHeight = wf2Var.getExtraInsetHeight();
                        int i = 0;
                        while (true) {
                            if (i >= currentPosition.m.length) {
                                int round = (Math.round(an.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                int size = arrayList.size();
                                while (true) {
                                    if (r8 < size) {
                                        nh7 nh7Var = (nh7) arrayList.get(r8);
                                        byte b = nh7Var.c;
                                        byte b2 = currentPosition.c;
                                        if (b != b2 || ((nh7Var.a == currentPosition.a && nh7Var.b == currentPosition.b && b == b2 && nh7Var.d == currentPosition.d) || b != b2)) {
                                            r8++;
                                        } else {
                                            round = de9.f(4.0f, (int) Math.ceil(max * nh7Var.f), round);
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
                if ((view instanceof wf2) && (currentMessagesGroup2 = (wf2Var2 = (wf2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList2 = currentMessagesGroup2.e;
                    nh7 currentPosition2 = wf2Var2.getCurrentPosition();
                    if (currentPosition2 != null && currentPosition2.m != null) {
                        Point point2 = an.q;
                        float max2 = Math.max(point2.x, point2.y) * 0.5f;
                        int extraInsetHeight2 = wf2Var2.getExtraInsetHeight();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= currentPosition2.m.length) {
                                int round2 = (Math.round(an.p * 7.0f) * (currentPosition2.d - currentPosition2.c)) + extraInsetHeight2;
                                int size2 = arrayList2.size();
                                while (true) {
                                    if (r8 < size2) {
                                        nh7 nh7Var2 = (nh7) arrayList2.get(r8);
                                        byte b3 = nh7Var2.c;
                                        byte b4 = currentPosition2.c;
                                        if (b3 != b4 || ((nh7Var2.a == currentPosition2.a && nh7Var2.b == currentPosition2.b && b3 == b4 && nh7Var2.d == currentPosition2.d) || b3 != b4)) {
                                            r8++;
                                        } else {
                                            round2 = de9.f(4.0f, (int) Math.ceil(max2 * nh7Var2.f), round2);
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
                if ((view instanceof wf2) && (currentMessagesGroup3 = (wf2Var3 = (wf2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList3 = currentMessagesGroup3.e;
                    nh7 currentPosition3 = wf2Var3.getCurrentPosition();
                    if (currentPosition3 != null && currentPosition3.m != null) {
                        Point point3 = an.q;
                        float max3 = Math.max(point3.x, point3.y) * 0.5f;
                        int extraInsetHeight3 = wf2Var3.getExtraInsetHeight();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= currentPosition3.m.length) {
                                int round3 = (Math.round(an.p * 7.0f) * (currentPosition3.d - currentPosition3.c)) + extraInsetHeight3;
                                int size3 = arrayList3.size();
                                while (true) {
                                    if (r8 < size3) {
                                        nh7 nh7Var3 = (nh7) arrayList3.get(r8);
                                        byte b5 = nh7Var3.c;
                                        byte b6 = currentPosition3.c;
                                        if (b5 != b6 || ((nh7Var3.a == currentPosition3.a && nh7Var3.b == currentPosition3.b && b5 == b6 && nh7Var3.d == currentPosition3.d) || b5 != b6)) {
                                            r8++;
                                        } else {
                                            round3 = de9.f(4.0f, (int) Math.ceil(max3 * nh7Var3.f), round3);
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
                if (view.getLayoutParams() instanceof qh5) {
                    qh5 qh5Var = (qh5) view.getLayoutParams();
                    if (qh5Var.f == 1) {
                        int M3 = an.M(2.3400002f);
                        int i4 = qh5Var.e;
                        rect.left = (i4 * M3) / 3;
                        rect.right = M3 - (((i4 + 1) * M3) / 3);
                        break;
                    }
                }
                break;
            case 11:
                yn9 yn9Var = (yn9) recyclerView.W(view);
                if (yn9Var == null) {
                    rect.left = an.M(4.0f);
                    rect.right = an.M(4.0f);
                    break;
                } else {
                    int b7 = yn9Var.b() % 4;
                    rect.left = b7 == 0 ? 0 : an.M(4.0f);
                    rect.right = b7 != 3 ? an.M(4.0f) : 0;
                    break;
                }
            case 12:
                yn9 yn9Var2 = (yn9) recyclerView.W(view);
                if (yn9Var2 == null) {
                    rect.left = an.M(4.0f);
                    rect.right = an.M(4.0f);
                    break;
                } else {
                    int b8 = yn9Var2.b() % 4;
                    rect.left = b8 == 0 ? 0 : an.M(4.0f);
                    rect.right = b8 != 3 ? an.M(4.0f) : 0;
                    break;
                }
            case 13:
                yn9 yn9Var3 = (yn9) recyclerView.W(view);
                if (yn9Var3 == null) {
                    rect.left = an.M(4.0f);
                    rect.right = an.M(4.0f);
                    break;
                } else if (yn9Var3.f == 5) {
                    int b9 = yn9Var3.b() % 4;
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
                if (U2 == mp9Var.b() - 1) {
                    rect.right = an.M(12.0f);
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, mp9Var);
                rect.top = 1;
                break;
        }
    }

    @Override // zo9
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
                    if (RecyclerView.U(childAt) < 0 || (childAt instanceof mh5) || (childAt2 instanceof mh5)) {
                        canvas2 = canvas;
                    } else {
                        float bottom = childAt.getBottom();
                        canvas2 = canvas;
                        canvas2.drawLine(qo6.a0 ? 0.0f : an.M(72.0f), bottom, width - (qo6.a0 ? an.M(72.0f) : 0), bottom, ord.h0);
                    }
                    i2++;
                    canvas = canvas2;
                }
                break;
        }
    }
}

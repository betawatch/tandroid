// default package

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ah3 extends j89 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ah3(byte b) {
        this.a = b;
    }

    @Override // j89
    public final void d(Rect rect, View view, RecyclerView recyclerView, w89 w89Var) {
        nb2 nb2Var;
        i57 currentMessagesGroup;
        nb2 nb2Var2;
        i57 currentMessagesGroup2;
        nb2 nb2Var3;
        i57 currentMessagesGroup3;
        switch (this.a) {
            case 0:
                int V = RecyclerView.V(view);
                rect.setEmpty();
                if (V != 1) {
                    if (V == 2) {
                        rect.left = pm.M(31.0f) + (-pm.M(85.0f));
                        break;
                    }
                } else {
                    rect.left = pm.M(31.0f) + (-pm.M(85.0f));
                    break;
                }
                break;
            case 1:
                rect.right = pm.M(2.0f);
                break;
            case 2:
                rect.right = pm.M(2.0f);
                break;
            case 3:
                super.d(rect, view, recyclerView, w89Var);
                int U = RecyclerView.U(view);
                rect.left = pm.M(8.0f);
                if (U == w89Var.b() - 1) {
                    rect.right = pm.M(10.0f);
                }
                if (U == 0) {
                    rect.left = pm.M(10.0f);
                    break;
                }
                break;
            case 4:
                int M = pm.M(4.0f);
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
                int M2 = pm.M(5.0f);
                rect.right = M2;
                rect.bottom = M2;
                break;
            case 6:
                RecyclerView.U(view);
                if (!vb5.t5) {
                    rect.set(pm.M(4.0f), 0, pm.M(4.0f), 0);
                    break;
                } else {
                    rect.set(0, pm.M(4.0f), 0, pm.M(4.0f));
                    break;
                }
            case 7:
                rect.top = pm.M(6.0f);
                break;
            case 8:
                rect.bottom = 0;
                if ((view instanceof nb2) && (currentMessagesGroup = (nb2Var = (nb2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList = currentMessagesGroup.e;
                    f57 currentPosition = nb2Var.getCurrentPosition();
                    if (currentPosition != null && currentPosition.m != null) {
                        Point point = pm.q;
                        float max = Math.max(point.x, point.y) * 0.5f;
                        int extraInsetHeight = nb2Var.getExtraInsetHeight();
                        int i = 0;
                        while (true) {
                            if (i >= currentPosition.m.length) {
                                int round = (Math.round(pm.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                int size = arrayList.size();
                                while (true) {
                                    if (r8 < size) {
                                        f57 f57Var = (f57) arrayList.get(r8);
                                        byte b = f57Var.c;
                                        byte b2 = currentPosition.c;
                                        if (b != b2 || ((f57Var.a == currentPosition.a && f57Var.b == currentPosition.b && b == b2 && f57Var.d == currentPosition.d) || b != b2)) {
                                            r8++;
                                        } else {
                                            round = s98.e(4.0f, (int) Math.ceil(max * f57Var.f), round);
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
                if ((view instanceof nb2) && (currentMessagesGroup2 = (nb2Var2 = (nb2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList2 = currentMessagesGroup2.e;
                    f57 currentPosition2 = nb2Var2.getCurrentPosition();
                    if (currentPosition2 != null && currentPosition2.m != null) {
                        Point point2 = pm.q;
                        float max2 = Math.max(point2.x, point2.y) * 0.5f;
                        int extraInsetHeight2 = nb2Var2.getExtraInsetHeight();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= currentPosition2.m.length) {
                                int round2 = (Math.round(pm.p * 7.0f) * (currentPosition2.d - currentPosition2.c)) + extraInsetHeight2;
                                int size2 = arrayList2.size();
                                while (true) {
                                    if (r8 < size2) {
                                        f57 f57Var2 = (f57) arrayList2.get(r8);
                                        byte b3 = f57Var2.c;
                                        byte b4 = currentPosition2.c;
                                        if (b3 != b4 || ((f57Var2.a == currentPosition2.a && f57Var2.b == currentPosition2.b && b3 == b4 && f57Var2.d == currentPosition2.d) || b3 != b4)) {
                                            r8++;
                                        } else {
                                            round2 = s98.e(4.0f, (int) Math.ceil(max2 * f57Var2.f), round2);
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
                if ((view instanceof nb2) && (currentMessagesGroup3 = (nb2Var3 = (nb2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList3 = currentMessagesGroup3.e;
                    f57 currentPosition3 = nb2Var3.getCurrentPosition();
                    if (currentPosition3 != null && currentPosition3.m != null) {
                        Point point3 = pm.q;
                        float max3 = Math.max(point3.x, point3.y) * 0.5f;
                        int extraInsetHeight3 = nb2Var3.getExtraInsetHeight();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= currentPosition3.m.length) {
                                int round3 = (Math.round(pm.p * 7.0f) * (currentPosition3.d - currentPosition3.c)) + extraInsetHeight3;
                                int size3 = arrayList3.size();
                                while (true) {
                                    if (r8 < size3) {
                                        f57 f57Var3 = (f57) arrayList3.get(r8);
                                        byte b5 = f57Var3.c;
                                        byte b6 = currentPosition3.c;
                                        if (b5 != b6 || ((f57Var3.a == currentPosition3.a && f57Var3.b == currentPosition3.b && b5 == b6 && f57Var3.d == currentPosition3.d) || b5 != b6)) {
                                            r8++;
                                        } else {
                                            round3 = s98.e(4.0f, (int) Math.ceil(max3 * f57Var3.f), round3);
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
                if (view.getLayoutParams() instanceof y85) {
                    y85 y85Var = (y85) view.getLayoutParams();
                    if (y85Var.f == 1) {
                        int M3 = pm.M(2.3400002f);
                        int i4 = y85Var.e;
                        rect.left = (i4 * M3) / 3;
                        rect.right = M3 - (((i4 + 1) * M3) / 3);
                        break;
                    }
                }
                break;
            case 12:
                k79 k79Var = (k79) recyclerView.W(view);
                if (k79Var == null) {
                    rect.left = pm.M(4.0f);
                    rect.right = pm.M(4.0f);
                    break;
                } else {
                    int b7 = k79Var.b() % 4;
                    rect.left = b7 == 0 ? 0 : pm.M(4.0f);
                    rect.right = b7 != 3 ? pm.M(4.0f) : 0;
                    break;
                }
            case 13:
                k79 k79Var2 = (k79) recyclerView.W(view);
                if (k79Var2 == null) {
                    rect.left = pm.M(4.0f);
                    rect.right = pm.M(4.0f);
                    break;
                } else {
                    int b8 = k79Var2.b() % 4;
                    rect.left = b8 == 0 ? 0 : pm.M(4.0f);
                    rect.right = b8 != 3 ? pm.M(4.0f) : 0;
                    break;
                }
            case 14:
                k79 k79Var3 = (k79) recyclerView.W(view);
                if (k79Var3 == null) {
                    rect.left = pm.M(4.0f);
                    rect.right = pm.M(4.0f);
                    break;
                } else if (k79Var3.f == 5) {
                    int b9 = k79Var3.b() % 4;
                    rect.left = b9 == 0 ? 0 : pm.M(4.0f);
                    rect.right = b9 != 3 ? pm.M(4.0f) : 0;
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
                rect.left = pm.M(12.0f);
                rect.top = 0;
                rect.bottom = 0;
                if (U2 == w89Var.b() - 1) {
                    rect.right = pm.M(12.0f);
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, w89Var);
                rect.top = 1;
                break;
        }
    }

    @Override // j89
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
                    if (RecyclerView.U(childAt) < 0 || (childAt instanceof u85) || (childAt2 instanceof u85)) {
                        canvas2 = canvas;
                    } else {
                        float bottom = childAt.getBottom();
                        canvas2 = canvas;
                        canvas2.drawLine(md6.a0 ? 0.0f : pm.M(72.0f), bottom, width - (md6.a0 ? pm.M(72.0f) : 0), bottom, eve.h0);
                    }
                    i2++;
                    canvas = canvas2;
                }
                break;
        }
    }
}

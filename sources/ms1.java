// default package

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ms1 extends sf9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ms1(byte b) {
        this.a = b;
    }

    @Override // sf9
    public final void d(Rect rect, View view, RecyclerView recyclerView, fg9 fg9Var) {
        vd2 vd2Var;
        ka7 currentMessagesGroup;
        vd2 vd2Var2;
        ka7 currentMessagesGroup2;
        vd2 vd2Var3;
        ka7 currentMessagesGroup3;
        vd2 vd2Var4;
        ka7 currentMessagesGroup4;
        switch (this.a) {
            case 0:
                rect.bottom = 0;
                if ((view instanceof vd2) && (currentMessagesGroup = (vd2Var = (vd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList = currentMessagesGroup.e;
                    ha7 currentPosition = vd2Var.getCurrentPosition();
                    if (currentPosition != null && currentPosition.m != null) {
                        Point point = bm.q;
                        float max = Math.max(point.x, point.y) * 0.5f;
                        int extraInsetHeight = vd2Var.getExtraInsetHeight();
                        int i = 0;
                        while (true) {
                            if (i >= currentPosition.m.length) {
                                int round = (Math.round(bm.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                int size = arrayList.size();
                                while (true) {
                                    if (r8 < size) {
                                        ha7 ha7Var = (ha7) arrayList.get(r8);
                                        byte b = ha7Var.c;
                                        byte b2 = currentPosition.c;
                                        if (b != b2 || ((ha7Var.a == currentPosition.a && ha7Var.b == currentPosition.b && b == b2 && ha7Var.d == currentPosition.d) || b != b2)) {
                                            r8++;
                                        } else {
                                            round = op9.f(4.0f, (int) Math.ceil(max * ha7Var.f), round);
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
                super.d(rect, view, recyclerView, fg9Var);
                int S = RecyclerView.S(view);
                rect.left = bm.M(8.0f);
                if (S == fg9Var.b() - 1) {
                    rect.right = bm.M(10.0f);
                }
                if (S == 0) {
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
                if (RecyclerView.S(view) % 3 != 2) {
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
                if ((view instanceof vd2) && (currentMessagesGroup2 = (vd2Var2 = (vd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList2 = currentMessagesGroup2.e;
                    ha7 currentPosition2 = vd2Var2.getCurrentPosition();
                    if (currentPosition2 != null && currentPosition2.m != null) {
                        Point point2 = bm.q;
                        float max2 = Math.max(point2.x, point2.y) * 0.5f;
                        int extraInsetHeight2 = vd2Var2.getExtraInsetHeight();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= currentPosition2.m.length) {
                                int round2 = (Math.round(bm.p * 7.0f) * (currentPosition2.d - currentPosition2.c)) + extraInsetHeight2;
                                int size2 = arrayList2.size();
                                while (true) {
                                    if (r8 < size2) {
                                        ha7 ha7Var2 = (ha7) arrayList2.get(r8);
                                        byte b3 = ha7Var2.c;
                                        byte b4 = currentPosition2.c;
                                        if (b3 != b4 || ((ha7Var2.a == currentPosition2.a && ha7Var2.b == currentPosition2.b && b3 == b4 && ha7Var2.d == currentPosition2.d) || b3 != b4)) {
                                            r8++;
                                        } else {
                                            round2 = op9.f(4.0f, (int) Math.ceil(max2 * ha7Var2.f), round2);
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
                if ((view instanceof vd2) && (currentMessagesGroup3 = (vd2Var3 = (vd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList3 = currentMessagesGroup3.e;
                    ha7 currentPosition3 = vd2Var3.getCurrentPosition();
                    if (currentPosition3 != null && currentPosition3.m != null) {
                        Point point3 = bm.q;
                        float max3 = Math.max(point3.x, point3.y) * 0.5f;
                        int extraInsetHeight3 = vd2Var3.getExtraInsetHeight();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= currentPosition3.m.length) {
                                int round3 = (Math.round(bm.p * 7.0f) * (currentPosition3.d - currentPosition3.c)) + extraInsetHeight3;
                                int size3 = arrayList3.size();
                                while (true) {
                                    if (r8 < size3) {
                                        ha7 ha7Var3 = (ha7) arrayList3.get(r8);
                                        byte b5 = ha7Var3.c;
                                        byte b6 = currentPosition3.c;
                                        if (b5 != b6 || ((ha7Var3.a == currentPosition3.a && ha7Var3.b == currentPosition3.b && b5 == b6 && ha7Var3.d == currentPosition3.d) || b5 != b6)) {
                                            r8++;
                                        } else {
                                            round3 = op9.f(4.0f, (int) Math.ceil(max3 * ha7Var3.f), round3);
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
                if ((view instanceof vd2) && (currentMessagesGroup4 = (vd2Var4 = (vd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList4 = currentMessagesGroup4.e;
                    ha7 currentPosition4 = vd2Var4.getCurrentPosition();
                    if (currentPosition4 != null && currentPosition4.m != null) {
                        Point point4 = bm.q;
                        float max4 = Math.max(point4.x, point4.y) * 0.5f;
                        int extraInsetHeight4 = vd2Var4.getExtraInsetHeight();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= currentPosition4.m.length) {
                                int round4 = (Math.round(bm.p * 7.0f) * (currentPosition4.d - currentPosition4.c)) + extraInsetHeight4;
                                int size4 = arrayList4.size();
                                while (true) {
                                    if (r8 < size4) {
                                        ha7 ha7Var4 = (ha7) arrayList4.get(r8);
                                        byte b7 = ha7Var4.c;
                                        byte b8 = currentPosition4.c;
                                        if (b7 != b8 || ((ha7Var4.a == currentPosition4.a && ha7Var4.b == currentPosition4.b && b7 == b8 && ha7Var4.d == currentPosition4.d) || b7 != b8)) {
                                            r8++;
                                        } else {
                                            round4 = op9.f(4.0f, (int) Math.ceil(max4 * ha7Var4.f), round4);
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
                if (view.getLayoutParams() instanceof fb5) {
                    fb5 fb5Var = (fb5) view.getLayoutParams();
                    if (fb5Var.f == 1) {
                        int M3 = bm.M(2.3400002f);
                        int i5 = fb5Var.e;
                        rect.left = (i5 * M3) / 3;
                        rect.right = M3 - (((i5 + 1) * M3) / 3);
                        break;
                    }
                }
                break;
            case 12:
                re9 re9Var = (re9) recyclerView.U(view);
                if (re9Var == null) {
                    rect.left = bm.M(4.0f);
                    rect.right = bm.M(4.0f);
                    break;
                } else {
                    int b9 = re9Var.b() % 4;
                    rect.left = b9 == 0 ? 0 : bm.M(4.0f);
                    rect.right = b9 != 3 ? bm.M(4.0f) : 0;
                    break;
                }
            case 13:
                re9 re9Var2 = (re9) recyclerView.U(view);
                if (re9Var2 == null) {
                    rect.left = bm.M(4.0f);
                    rect.right = bm.M(4.0f);
                    break;
                } else {
                    int b10 = re9Var2.b() % 4;
                    rect.left = b10 == 0 ? 0 : bm.M(4.0f);
                    rect.right = b10 != 3 ? bm.M(4.0f) : 0;
                    break;
                }
            case 14:
                re9 re9Var3 = (re9) recyclerView.U(view);
                if (re9Var3 == null) {
                    rect.left = bm.M(4.0f);
                    rect.right = bm.M(4.0f);
                    break;
                } else if (re9Var3.f == 5) {
                    int b11 = re9Var3.b() % 4;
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
                int S2 = RecyclerView.S(view);
                rect.left = bm.M(12.0f);
                rect.top = 0;
                rect.bottom = 0;
                if (S2 == fg9Var.b() - 1) {
                    rect.right = bm.M(12.0f);
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, fg9Var);
                rect.top = 1;
                break;
        }
    }

    @Override // sf9
    public final void e(Canvas canvas, RecyclerView recyclerView) {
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
                    if (RecyclerView.S(childAt) < 0 || (childAt instanceof bb5) || (childAt2 instanceof bb5)) {
                        canvas2 = canvas;
                    } else {
                        float bottom = childAt.getBottom();
                        canvas2 = canvas;
                        canvas2.drawLine(kh6.a0 ? 0.0f : bm.M(72.0f), bottom, width - (kh6.a0 ? bm.M(72.0f) : 0), bottom, nwb.j0);
                    }
                    i2++;
                    canvas = canvas2;
                }
                break;
        }
    }
}

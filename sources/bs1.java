// default package

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bs1 extends ga9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ bs1(byte b) {
        this.a = b;
    }

    @Override // ga9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ua9 ua9Var) {
        bd2 bd2Var;
        n67 currentMessagesGroup;
        bd2 bd2Var2;
        n67 currentMessagesGroup2;
        bd2 bd2Var3;
        n67 currentMessagesGroup3;
        bd2 bd2Var4;
        n67 currentMessagesGroup4;
        switch (this.a) {
            case 0:
                rect.bottom = 0;
                if ((view instanceof bd2) && (currentMessagesGroup = (bd2Var = (bd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList = currentMessagesGroup.e;
                    k67 currentPosition = bd2Var.getCurrentPosition();
                    if (currentPosition != null && currentPosition.m != null) {
                        Point point = hm.q;
                        float max = Math.max(point.x, point.y) * 0.5f;
                        int extraInsetHeight = bd2Var.getExtraInsetHeight();
                        int i = 0;
                        while (true) {
                            if (i >= currentPosition.m.length) {
                                int round = (Math.round(hm.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                int size = arrayList.size();
                                while (true) {
                                    if (r8 < size) {
                                        k67 k67Var = (k67) arrayList.get(r8);
                                        byte b = k67Var.c;
                                        byte b2 = currentPosition.c;
                                        if (b != b2 || ((k67Var.a == currentPosition.a && k67Var.b == currentPosition.b && b == b2 && k67Var.d == currentPosition.d) || b != b2)) {
                                            r8++;
                                        } else {
                                            round = mk9.f(4.0f, (int) Math.ceil(max * k67Var.f), round);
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
                        rect.left = hm.L(31.0f) + (-hm.L(85.0f));
                        break;
                    }
                } else {
                    rect.left = hm.L(31.0f) + (-hm.L(85.0f));
                    break;
                }
                break;
            case 2:
                rect.right = hm.L(2.0f);
                break;
            case 3:
                rect.right = hm.L(2.0f);
                break;
            case 4:
                super.d(rect, view, recyclerView, ua9Var);
                int S = RecyclerView.S(view);
                rect.left = hm.L(8.0f);
                if (S == ua9Var.b() - 1) {
                    rect.right = hm.L(10.0f);
                }
                if (S == 0) {
                    rect.left = hm.L(10.0f);
                    break;
                }
                break;
            case 5:
                int L = hm.L(4.0f);
                rect.top = 0;
                rect.bottom = L;
                rect.right = L;
                rect.left = L;
                if (RecyclerView.S(view) % 3 != 2) {
                    rect.right = 0;
                    break;
                }
                break;
            case 6:
                int L2 = hm.L(5.0f);
                rect.right = L2;
                rect.bottom = L2;
                break;
            case 7:
                rect.top = hm.L(6.0f);
                break;
            case 8:
                rect.bottom = 0;
                if ((view instanceof bd2) && (currentMessagesGroup2 = (bd2Var2 = (bd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList2 = currentMessagesGroup2.e;
                    k67 currentPosition2 = bd2Var2.getCurrentPosition();
                    if (currentPosition2 != null && currentPosition2.m != null) {
                        Point point2 = hm.q;
                        float max2 = Math.max(point2.x, point2.y) * 0.5f;
                        int extraInsetHeight2 = bd2Var2.getExtraInsetHeight();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= currentPosition2.m.length) {
                                int round2 = (Math.round(hm.p * 7.0f) * (currentPosition2.d - currentPosition2.c)) + extraInsetHeight2;
                                int size2 = arrayList2.size();
                                while (true) {
                                    if (r8 < size2) {
                                        k67 k67Var2 = (k67) arrayList2.get(r8);
                                        byte b3 = k67Var2.c;
                                        byte b4 = currentPosition2.c;
                                        if (b3 != b4 || ((k67Var2.a == currentPosition2.a && k67Var2.b == currentPosition2.b && b3 == b4 && k67Var2.d == currentPosition2.d) || b3 != b4)) {
                                            r8++;
                                        } else {
                                            round2 = mk9.f(4.0f, (int) Math.ceil(max2 * k67Var2.f), round2);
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
                if ((view instanceof bd2) && (currentMessagesGroup3 = (bd2Var3 = (bd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList3 = currentMessagesGroup3.e;
                    k67 currentPosition3 = bd2Var3.getCurrentPosition();
                    if (currentPosition3 != null && currentPosition3.m != null) {
                        Point point3 = hm.q;
                        float max3 = Math.max(point3.x, point3.y) * 0.5f;
                        int extraInsetHeight3 = bd2Var3.getExtraInsetHeight();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= currentPosition3.m.length) {
                                int round3 = (Math.round(hm.p * 7.0f) * (currentPosition3.d - currentPosition3.c)) + extraInsetHeight3;
                                int size3 = arrayList3.size();
                                while (true) {
                                    if (r8 < size3) {
                                        k67 k67Var3 = (k67) arrayList3.get(r8);
                                        byte b5 = k67Var3.c;
                                        byte b6 = currentPosition3.c;
                                        if (b5 != b6 || ((k67Var3.a == currentPosition3.a && k67Var3.b == currentPosition3.b && b5 == b6 && k67Var3.d == currentPosition3.d) || b5 != b6)) {
                                            r8++;
                                        } else {
                                            round3 = mk9.f(4.0f, (int) Math.ceil(max3 * k67Var3.f), round3);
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
                if ((view instanceof bd2) && (currentMessagesGroup4 = (bd2Var4 = (bd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList4 = currentMessagesGroup4.e;
                    k67 currentPosition4 = bd2Var4.getCurrentPosition();
                    if (currentPosition4 != null && currentPosition4.m != null) {
                        Point point4 = hm.q;
                        float max4 = Math.max(point4.x, point4.y) * 0.5f;
                        int extraInsetHeight4 = bd2Var4.getExtraInsetHeight();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= currentPosition4.m.length) {
                                int round4 = (Math.round(hm.p * 7.0f) * (currentPosition4.d - currentPosition4.c)) + extraInsetHeight4;
                                int size4 = arrayList4.size();
                                while (true) {
                                    if (r8 < size4) {
                                        k67 k67Var4 = (k67) arrayList4.get(r8);
                                        byte b7 = k67Var4.c;
                                        byte b8 = currentPosition4.c;
                                        if (b7 != b8 || ((k67Var4.a == currentPosition4.a && k67Var4.b == currentPosition4.b && b7 == b8 && k67Var4.d == currentPosition4.d) || b7 != b8)) {
                                            r8++;
                                        } else {
                                            round4 = mk9.f(4.0f, (int) Math.ceil(max4 * k67Var4.f), round4);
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
                e99 e99Var = (e99) recyclerView.U(view);
                if (e99Var == null) {
                    rect.left = hm.L(4.0f);
                    rect.right = hm.L(4.0f);
                    break;
                } else {
                    int b9 = e99Var.b() % 4;
                    rect.left = b9 == 0 ? 0 : hm.L(4.0f);
                    rect.right = b9 != 3 ? hm.L(4.0f) : 0;
                    break;
                }
            case 12:
                e99 e99Var2 = (e99) recyclerView.U(view);
                if (e99Var2 == null) {
                    rect.left = hm.L(4.0f);
                    rect.right = hm.L(4.0f);
                    break;
                } else {
                    int b10 = e99Var2.b() % 4;
                    rect.left = b10 == 0 ? 0 : hm.L(4.0f);
                    rect.right = b10 != 3 ? hm.L(4.0f) : 0;
                    break;
                }
            case 13:
                e99 e99Var3 = (e99) recyclerView.U(view);
                if (e99Var3 == null) {
                    rect.left = hm.L(4.0f);
                    rect.right = hm.L(4.0f);
                    break;
                } else if (e99Var3.f == 5) {
                    int b11 = e99Var3.b() % 4;
                    rect.left = b11 == 0 ? 0 : hm.L(4.0f);
                    rect.right = b11 != 3 ? hm.L(4.0f) : 0;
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
                rect.left = hm.L(12.0f);
                rect.top = 0;
                rect.bottom = 0;
                if (S2 == ua9Var.b() - 1) {
                    rect.right = hm.L(12.0f);
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, ua9Var);
                rect.top = 1;
                break;
        }
    }

    @Override // ga9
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
                    if (RecyclerView.S(childAt) < 0 || (childAt instanceof h75) || (childAt2 instanceof h75)) {
                        canvas2 = canvas;
                    } else {
                        float bottom = childAt.getBottom();
                        canvas2 = canvas;
                        canvas2.drawLine(nd6.a0 ? 0.0f : hm.L(72.0f), bottom, width - (nd6.a0 ? hm.L(72.0f) : 0), bottom, brb.j0);
                    }
                    i2++;
                    canvas = canvas2;
                }
                break;
        }
    }
}

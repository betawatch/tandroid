// default package

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class dr1 extends x99 {
    public final /* synthetic */ byte a;

    public /* synthetic */ dr1(byte b) {
        this.a = b;
    }

    @Override // x99
    public final void d(Rect rect, View view, RecyclerView recyclerView, ka9 ka9Var) {
        ec2 ec2Var;
        t57 currentMessagesGroup;
        ec2 ec2Var2;
        t57 currentMessagesGroup2;
        ec2 ec2Var3;
        t57 currentMessagesGroup3;
        ec2 ec2Var4;
        t57 currentMessagesGroup4;
        switch (this.a) {
            case 0:
                rect.bottom = 0;
                if ((view instanceof ec2) && (currentMessagesGroup = (ec2Var = (ec2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList = currentMessagesGroup.e;
                    q57 currentPosition = ec2Var.getCurrentPosition();
                    if (currentPosition != null && currentPosition.m != null) {
                        Point point = gl.q;
                        float max = Math.max(point.x, point.y) * 0.5f;
                        int extraInsetHeight = ec2Var.getExtraInsetHeight();
                        int i = 0;
                        while (true) {
                            if (i >= currentPosition.m.length) {
                                int round = (Math.round(gl.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                int size = arrayList.size();
                                while (true) {
                                    if (r8 < size) {
                                        q57 q57Var = (q57) arrayList.get(r8);
                                        byte b = q57Var.c;
                                        byte b2 = currentPosition.c;
                                        if (b != b2 || ((q57Var.a == currentPosition.a && q57Var.b == currentPosition.b && b == b2 && q57Var.d == currentPosition.d) || b != b2)) {
                                            r8++;
                                        } else {
                                            round = ck9.f(4.0f, (int) Math.ceil(max * q57Var.f), round);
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
                super.d(rect, view, recyclerView, ka9Var);
                int S = RecyclerView.S(view);
                rect.left = gl.M(8.0f);
                if (S == ka9Var.b() - 1) {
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
                if ((view instanceof ec2) && (currentMessagesGroup2 = (ec2Var2 = (ec2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList2 = currentMessagesGroup2.e;
                    q57 currentPosition2 = ec2Var2.getCurrentPosition();
                    if (currentPosition2 != null && currentPosition2.m != null) {
                        Point point2 = gl.q;
                        float max2 = Math.max(point2.x, point2.y) * 0.5f;
                        int extraInsetHeight2 = ec2Var2.getExtraInsetHeight();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= currentPosition2.m.length) {
                                int round2 = (Math.round(gl.p * 7.0f) * (currentPosition2.d - currentPosition2.c)) + extraInsetHeight2;
                                int size2 = arrayList2.size();
                                while (true) {
                                    if (r8 < size2) {
                                        q57 q57Var2 = (q57) arrayList2.get(r8);
                                        byte b3 = q57Var2.c;
                                        byte b4 = currentPosition2.c;
                                        if (b3 != b4 || ((q57Var2.a == currentPosition2.a && q57Var2.b == currentPosition2.b && b3 == b4 && q57Var2.d == currentPosition2.d) || b3 != b4)) {
                                            r8++;
                                        } else {
                                            round2 = ck9.f(4.0f, (int) Math.ceil(max2 * q57Var2.f), round2);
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
                if ((view instanceof ec2) && (currentMessagesGroup3 = (ec2Var3 = (ec2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList3 = currentMessagesGroup3.e;
                    q57 currentPosition3 = ec2Var3.getCurrentPosition();
                    if (currentPosition3 != null && currentPosition3.m != null) {
                        Point point3 = gl.q;
                        float max3 = Math.max(point3.x, point3.y) * 0.5f;
                        int extraInsetHeight3 = ec2Var3.getExtraInsetHeight();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= currentPosition3.m.length) {
                                int round3 = (Math.round(gl.p * 7.0f) * (currentPosition3.d - currentPosition3.c)) + extraInsetHeight3;
                                int size3 = arrayList3.size();
                                while (true) {
                                    if (r8 < size3) {
                                        q57 q57Var3 = (q57) arrayList3.get(r8);
                                        byte b5 = q57Var3.c;
                                        byte b6 = currentPosition3.c;
                                        if (b5 != b6 || ((q57Var3.a == currentPosition3.a && q57Var3.b == currentPosition3.b && b5 == b6 && q57Var3.d == currentPosition3.d) || b5 != b6)) {
                                            r8++;
                                        } else {
                                            round3 = ck9.f(4.0f, (int) Math.ceil(max3 * q57Var3.f), round3);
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
                if ((view instanceof ec2) && (currentMessagesGroup4 = (ec2Var4 = (ec2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList4 = currentMessagesGroup4.e;
                    q57 currentPosition4 = ec2Var4.getCurrentPosition();
                    if (currentPosition4 != null && currentPosition4.m != null) {
                        Point point4 = gl.q;
                        float max4 = Math.max(point4.x, point4.y) * 0.5f;
                        int extraInsetHeight4 = ec2Var4.getExtraInsetHeight();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= currentPosition4.m.length) {
                                int round4 = (Math.round(gl.p * 7.0f) * (currentPosition4.d - currentPosition4.c)) + extraInsetHeight4;
                                int size4 = arrayList4.size();
                                while (true) {
                                    if (r8 < size4) {
                                        q57 q57Var4 = (q57) arrayList4.get(r8);
                                        byte b7 = q57Var4.c;
                                        byte b8 = currentPosition4.c;
                                        if (b7 != b8 || ((q57Var4.a == currentPosition4.a && q57Var4.b == currentPosition4.b && b7 == b8 && q57Var4.d == currentPosition4.d) || b7 != b8)) {
                                            r8++;
                                        } else {
                                            round4 = ck9.f(4.0f, (int) Math.ceil(max4 * q57Var4.f), round4);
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
                v89 v89Var = (v89) recyclerView.U(view);
                if (v89Var == null) {
                    rect.left = gl.M(4.0f);
                    rect.right = gl.M(4.0f);
                    break;
                } else {
                    int b9 = v89Var.b() % 4;
                    rect.left = b9 == 0 ? 0 : gl.M(4.0f);
                    rect.right = b9 != 3 ? gl.M(4.0f) : 0;
                    break;
                }
            case 12:
                v89 v89Var2 = (v89) recyclerView.U(view);
                if (v89Var2 == null) {
                    rect.left = gl.M(4.0f);
                    rect.right = gl.M(4.0f);
                    break;
                } else {
                    int b10 = v89Var2.b() % 4;
                    rect.left = b10 == 0 ? 0 : gl.M(4.0f);
                    rect.right = b10 != 3 ? gl.M(4.0f) : 0;
                    break;
                }
            case 13:
                v89 v89Var3 = (v89) recyclerView.U(view);
                if (v89Var3 == null) {
                    rect.left = gl.M(4.0f);
                    rect.right = gl.M(4.0f);
                    break;
                } else if (v89Var3.f == 5) {
                    int b11 = v89Var3.b() % 4;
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
                if (S2 == ka9Var.b() - 1) {
                    rect.right = gl.M(12.0f);
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, ka9Var);
                rect.top = 1;
                break;
        }
    }

    @Override // x99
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
                    if (RecyclerView.S(childAt) < 0 || (childAt instanceof m65) || (childAt2 instanceof m65)) {
                        canvas2 = canvas;
                    } else {
                        float bottom = childAt.getBottom();
                        canvas2 = canvas;
                        canvas2.drawLine(sc6.a0 ? 0.0f : gl.M(72.0f), bottom, width - (sc6.a0 ? gl.M(72.0f) : 0), bottom, pqb.j0);
                    }
                    i2++;
                    canvas = canvas2;
                }
                break;
        }
    }
}

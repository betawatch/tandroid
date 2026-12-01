// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jr extends hc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jr(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // hc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, vc9 vc9Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                nr nrVar = (nr) obj;
                int b2 = recyclerView.U(view).b();
                if (b2 == 0) {
                    rect.left = gl.M(18.0f);
                }
                if (b2 != nrVar.getAdapter().b() - 1) {
                    int b3 = nrVar.getAdapter().b();
                    if (b3 != 4) {
                        rect.right = gl.M(24.0f);
                        break;
                    } else {
                        rect.right = ((nrVar.getWidth() - gl.M(36.0f)) - (gl.M(58.0f) * b3)) / (b3 - 1);
                        break;
                    }
                } else {
                    rect.right = gl.M(18.0f);
                    break;
                }
            case 1:
                if (RecyclerView.S(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = gl.M(4.0f);
                    break;
                }
                break;
            case 2:
                io3 io3Var = (io3) obj;
                if (io3Var.G0 > 0.0f && RecyclerView.S(view) == 0) {
                    rect.bottom += (int) io3Var.G0;
                    break;
                }
                break;
            case 3:
                rect.right = ((sx3) obj).e.C1(RecyclerView.S(view)) ? 0 : gl.M(4.0f);
                rect.bottom = gl.M(4.0f);
                break;
            case 4:
                boolean z = view instanceof tz3;
                gw gwVar = ((uz3) obj).m1;
                if (!z) {
                    gwVar.getClass();
                    if (RecyclerView.S(view) == 1) {
                        rect.top = gl.M(14.0f);
                        break;
                    }
                } else {
                    rect.left = -gwVar.getPaddingLeft();
                    rect.right = -gwVar.getPaddingRight();
                    break;
                }
                break;
            case 5:
                x34 x34Var = (x34) obj;
                k24 k24Var = x34Var.Q;
                if (!(view instanceof u8b)) {
                    if (!(view instanceof tb9) && !(view instanceof p24)) {
                        if (view instanceof ne0) {
                            rect.bottom = gl.M(12.0f);
                            break;
                        }
                    } else {
                        rect.left = -k24Var.getPaddingLeft();
                        rect.right = -k24Var.getPaddingRight();
                        if (view instanceof p24) {
                            rect.top = gl.M(8.0f);
                            break;
                        }
                    }
                } else {
                    rect.left = gl.M(5.0f);
                    rect.right = gl.M(5.0f);
                    if (RecyclerView.S(view) + 1 > x34Var.S.F && !bgc.h(x34Var.d1).p() && !x34Var.V0) {
                        rect.top = gl.M(10.0f);
                        break;
                    }
                }
                break;
            case 6:
                if (RecyclerView.S(view) == ((k97) obj).c.size() - 1) {
                    rect.bottom = gl.M(4.0f);
                    break;
                }
                break;
            case 7:
                super.d(rect, view, recyclerView, vc9Var);
                bm7 bm7Var = (bm7) obj;
                if (RecyclerView.S(view) == bm7Var.T1.size()) {
                    rect.bottom = bm7Var.c2;
                    break;
                }
                break;
            case 8:
                int S = RecyclerView.S(view);
                j88 j88Var = (j88) obj;
                int i = j88Var.c0;
                if (S >= i) {
                    int i2 = j88Var.g0;
                    if (S < i + i2) {
                        int i3 = S - i;
                        int i4 = i3 / 3;
                        boolean z2 = i4 == 0;
                        boolean z3 = i4 == (i2 - 1) / 3;
                        int i5 = i3 % 3;
                        boolean z4 = i5 == 0;
                        boolean z5 = i5 == 2;
                        rect.top = z2 ? gl.M(8.0f) : 0;
                        rect.bottom = z3 ? gl.M(8.0f) : 0;
                        rect.left = z4 ? gl.M(10.0f) : 0;
                        rect.right = z5 ? gl.M(10.0f) : 0;
                        break;
                    }
                }
                break;
            case 9:
                super.d(rect, view, recyclerView, vc9Var);
                o7a o7aVar = (o7a) obj;
                if (RecyclerView.S(view) == o7aVar.U1.size()) {
                    rect.bottom = o7aVar.g2;
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, vc9Var);
                vgc vgcVar = (vgc) obj;
                if (RecyclerView.S(view) == vgcVar.W1.size()) {
                    rect.bottom = vgcVar.g2;
                    break;
                }
                break;
        }
    }
}

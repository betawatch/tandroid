// default package

import android.animation.ValueAnimator;
import android.graphics.Path;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class nwa extends Path {
    public final /* synthetic */ View a;
    public final /* synthetic */ Layout b;
    public final /* synthetic */ Stack c;
    public final /* synthetic */ List d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ ArrayList g;

    public nwa(View view, Layout layout, Stack stack, List list, int i, int i2, ArrayList arrayList) {
        this.a = view;
        this.b = layout;
        this.c = stack;
        this.d = list;
        this.e = i;
        this.f = i2;
        this.g = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a6 A[LOOP:1: B:28:0x0099->B:30:0x00a6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // android.graphics.Path
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void addRect(float f, float f2, float f3, float f4, Path.Direction direction) {
        swa swaVar;
        ArrayList arrayList;
        ValueAnimator valueAnimator;
        int b;
        Stack stack;
        View view;
        Stack stack2 = this.c;
        int i = 0;
        if (stack2 != null) {
            short s = swa.A;
            if (!stack2.isEmpty()) {
                swaVar = (swa) stack2.remove(0);
                swaVar.y = false;
                arrayList = this.g;
                if (arrayList != null) {
                    float f5 = (f2 + f4) / 2.0f;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        }
                        g89 g89Var = (g89) arrayList.get(i);
                        if (f5 >= g89Var.b && f5 <= g89Var.c) {
                            swaVar.y = true;
                            break;
                        }
                        i++;
                    }
                }
                swaVar.n = -1.0f;
                valueAnimator = swaVar.r;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                swaVar.p = true;
                int max = (int) Math.max(f, this.e);
                int i2 = (int) f2;
                int i3 = this.f;
                swaVar.setBounds(max, i2, (int) Math.min(f3, i3 > 0 ? 2.1474836E9f : i3), (int) f4);
                swaVar.i(this.b.getPaint().getColor());
                swaVar.t = hv3.c;
                int width = swaVar.getBounds().width() / pl.M(6.0f);
                byte b2 = swa.B;
                b = p1f.b(width * b2, b2, swa.A);
                stack = swaVar.c;
                swaVar.d = b;
                while (swaVar.h.size() + stack.size() < b) {
                    stack.push(new owa());
                }
                view = this.a;
                if (view != null) {
                    swaVar.i = view;
                }
                this.d.add(swaVar);
            }
        }
        swaVar = new swa();
        swaVar.y = false;
        arrayList = this.g;
        if (arrayList != null) {
        }
        swaVar.n = -1.0f;
        valueAnimator = swaVar.r;
        if (valueAnimator != null) {
        }
        swaVar.p = true;
        int max2 = (int) Math.max(f, this.e);
        int i22 = (int) f2;
        int i32 = this.f;
        swaVar.setBounds(max2, i22, (int) Math.min(f3, i32 > 0 ? 2.1474836E9f : i32), (int) f4);
        swaVar.i(this.b.getPaint().getColor());
        swaVar.t = hv3.c;
        int width2 = swaVar.getBounds().width() / pl.M(6.0f);
        byte b22 = swa.B;
        b = p1f.b(width2 * b22, b22, swa.A);
        stack = swaVar.c;
        swaVar.d = b;
        while (swaVar.h.size() + stack.size() < b) {
        }
        view = this.a;
        if (view != null) {
        }
        this.d.add(swaVar);
    }
}

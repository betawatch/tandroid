// default package

import android.animation.ValueAnimator;
import android.graphics.Path;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class cta extends Path {
    public final /* synthetic */ View a;
    public final /* synthetic */ Layout b;
    public final /* synthetic */ Stack c;
    public final /* synthetic */ List d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ ArrayList g;

    public cta(View view, Layout layout, Stack stack, List list, int i, int i2, ArrayList arrayList) {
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
        hta htaVar;
        ArrayList arrayList;
        ValueAnimator valueAnimator;
        int b;
        Stack stack;
        View view;
        Stack stack2 = this.c;
        int i = 0;
        if (stack2 != null) {
            short s = hta.A;
            if (!stack2.isEmpty()) {
                htaVar = (hta) stack2.remove(0);
                htaVar.y = false;
                arrayList = this.g;
                if (arrayList != null) {
                    float f5 = (f2 + f4) / 2.0f;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        }
                        b59 b59Var = (b59) arrayList.get(i);
                        if (f5 >= b59Var.b && f5 <= b59Var.c) {
                            htaVar.y = true;
                            break;
                        }
                        i++;
                    }
                }
                htaVar.n = -1.0f;
                valueAnimator = htaVar.r;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                htaVar.p = true;
                int max = (int) Math.max(f, this.e);
                int i2 = (int) f2;
                int i3 = this.f;
                htaVar.setBounds(max, i2, (int) Math.min(f3, i3 > 0 ? 2.1474836E9f : i3), (int) f4);
                htaVar.i(this.b.getPaint().getColor());
                htaVar.t = rt3.c;
                int width = htaVar.getBounds().width() / hl.M(6.0f);
                byte b2 = hta.B;
                b = xxe.b(width * b2, b2, hta.A);
                stack = htaVar.c;
                htaVar.d = b;
                while (htaVar.h.size() + stack.size() < b) {
                    stack.push(new dta());
                }
                view = this.a;
                if (view != null) {
                    htaVar.i = view;
                }
                this.d.add(htaVar);
            }
        }
        htaVar = new hta();
        htaVar.y = false;
        arrayList = this.g;
        if (arrayList != null) {
        }
        htaVar.n = -1.0f;
        valueAnimator = htaVar.r;
        if (valueAnimator != null) {
        }
        htaVar.p = true;
        int max2 = (int) Math.max(f, this.e);
        int i22 = (int) f2;
        int i32 = this.f;
        htaVar.setBounds(max2, i22, (int) Math.min(f3, i32 > 0 ? 2.1474836E9f : i32), (int) f4);
        htaVar.i(this.b.getPaint().getColor());
        htaVar.t = rt3.c;
        int width2 = htaVar.getBounds().width() / hl.M(6.0f);
        byte b22 = hta.B;
        b = xxe.b(width2 * b22, b22, hta.A);
        stack = htaVar.c;
        htaVar.d = b;
        while (htaVar.h.size() + stack.size() < b) {
        }
        view = this.a;
        if (view != null) {
        }
        this.d.add(htaVar);
    }
}

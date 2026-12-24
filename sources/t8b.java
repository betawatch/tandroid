// default package

import android.animation.ValueAnimator;
import android.graphics.Path;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class t8b extends Path {
    public final /* synthetic */ View a;
    public final /* synthetic */ Layout b;
    public final /* synthetic */ Stack c;
    public final /* synthetic */ List d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ ArrayList g;

    public t8b(View view, Layout layout, Stack stack, List list, int i, int i2, ArrayList arrayList) {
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
        y8b y8bVar;
        ArrayList arrayList;
        ValueAnimator valueAnimator;
        int b;
        Stack stack;
        View view;
        Stack stack2 = this.c;
        int i = 0;
        if (stack2 != null) {
            short s = y8b.A;
            if (!stack2.isEmpty()) {
                y8bVar = (y8b) stack2.remove(0);
                y8bVar.y = false;
                arrayList = this.g;
                if (arrayList != null) {
                    float f5 = (f2 + f4) / 2.0f;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        }
                        hj9 hj9Var = (hj9) arrayList.get(i);
                        if (f5 >= hj9Var.b && f5 <= hj9Var.c) {
                            y8bVar.y = true;
                            break;
                        }
                        i++;
                    }
                }
                y8bVar.n = -1.0f;
                valueAnimator = y8bVar.r;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                y8bVar.p = true;
                int max = (int) Math.max(f, this.e);
                int i2 = (int) f2;
                int i3 = this.f;
                y8bVar.setBounds(max, i2, (int) Math.min(f3, i3 > 0 ? 2.1474836E9f : i3), (int) f4);
                y8bVar.h(this.b.getPaint().getColor());
                y8bVar.t = zz3.c;
                int width = y8bVar.getBounds().width() / cn.M(6.0f);
                byte b2 = y8b.B;
                b = qhf.b(width * b2, b2, y8b.A);
                stack = y8bVar.c;
                y8bVar.d = b;
                while (y8bVar.h.size() + stack.size() < b) {
                    stack.push(new u8b());
                }
                view = this.a;
                if (view != null) {
                    y8bVar.i = view;
                }
                this.d.add(y8bVar);
            }
        }
        y8bVar = new y8b();
        y8bVar.y = false;
        arrayList = this.g;
        if (arrayList != null) {
        }
        y8bVar.n = -1.0f;
        valueAnimator = y8bVar.r;
        if (valueAnimator != null) {
        }
        y8bVar.p = true;
        int max2 = (int) Math.max(f, this.e);
        int i22 = (int) f2;
        int i32 = this.f;
        y8bVar.setBounds(max2, i22, (int) Math.min(f3, i32 > 0 ? 2.1474836E9f : i32), (int) f4);
        y8bVar.h(this.b.getPaint().getColor());
        y8bVar.t = zz3.c;
        int width2 = y8bVar.getBounds().width() / cn.M(6.0f);
        byte b22 = y8b.B;
        b = qhf.b(width2 * b22, b22, y8b.A);
        stack = y8bVar.c;
        y8bVar.d = b;
        while (y8bVar.h.size() + stack.size() < b) {
        }
        view = this.a;
        if (view != null) {
        }
        this.d.add(y8bVar);
    }
}

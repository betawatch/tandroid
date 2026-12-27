// default package

import android.animation.ValueAnimator;
import android.graphics.Path;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class n7b extends Path {
    public final /* synthetic */ View a;
    public final /* synthetic */ Layout b;
    public final /* synthetic */ Stack c;
    public final /* synthetic */ List d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ ArrayList g;

    public n7b(View view, Layout layout, Stack stack, List list, int i, int i2, ArrayList arrayList) {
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
        s7b s7bVar;
        ArrayList arrayList;
        ValueAnimator valueAnimator;
        int b;
        Stack stack;
        View view;
        Stack stack2 = this.c;
        int i = 0;
        if (stack2 != null) {
            short s = s7b.A;
            if (!stack2.isEmpty()) {
                s7bVar = (s7b) stack2.remove(0);
                s7bVar.y = false;
                arrayList = this.g;
                if (arrayList != null) {
                    float f5 = (f2 + f4) / 2.0f;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        }
                        ci9 ci9Var = (ci9) arrayList.get(i);
                        if (f5 >= ci9Var.b && f5 <= ci9Var.c) {
                            s7bVar.y = true;
                            break;
                        }
                        i++;
                    }
                }
                s7bVar.n = -1.0f;
                valueAnimator = s7bVar.r;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                s7bVar.p = true;
                int max = (int) Math.max(f, this.e);
                int i2 = (int) f2;
                int i3 = this.f;
                s7bVar.setBounds(max, i2, (int) Math.min(f3, i3 > 0 ? 2.1474836E9f : i3), (int) f4);
                s7bVar.h(this.b.getPaint().getColor());
                s7bVar.t = sz3.c;
                int width = s7bVar.getBounds().width() / an.M(6.0f);
                byte b2 = s7b.B;
                b = lzg.b(width * b2, b2, s7b.A);
                stack = s7bVar.c;
                s7bVar.d = b;
                while (s7bVar.h.size() + stack.size() < b) {
                    stack.push(new o7b());
                }
                view = this.a;
                if (view != null) {
                    s7bVar.i = view;
                }
                this.d.add(s7bVar);
            }
        }
        s7bVar = new s7b();
        s7bVar.y = false;
        arrayList = this.g;
        if (arrayList != null) {
        }
        s7bVar.n = -1.0f;
        valueAnimator = s7bVar.r;
        if (valueAnimator != null) {
        }
        s7bVar.p = true;
        int max2 = (int) Math.max(f, this.e);
        int i22 = (int) f2;
        int i32 = this.f;
        s7bVar.setBounds(max2, i22, (int) Math.min(f3, i32 > 0 ? 2.1474836E9f : i32), (int) f4);
        s7bVar.h(this.b.getPaint().getColor());
        s7bVar.t = sz3.c;
        int width2 = s7bVar.getBounds().width() / an.M(6.0f);
        byte b22 = s7b.B;
        b = lzg.b(width2 * b22, b22, s7b.A);
        stack = s7bVar.c;
        s7bVar.d = b;
        while (s7bVar.h.size() + stack.size() < b) {
        }
        view = this.a;
        if (view != null) {
        }
        this.d.add(s7bVar);
    }
}

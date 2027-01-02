// default package

import java.util.ArrayList;
import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nc6 implements Runnable {
    public final h1d a;
    public final ArrayList b;
    public final String c;
    public final String d;
    public final pc6 e;
    public String f = "";
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public nc6(h1d h1dVar, ArrayList arrayList, String str, String str2, pc6 pc6Var) {
        this.a = h1dVar;
        this.b = arrayList;
        this.c = str;
        this.d = str2;
        this.e = pc6Var;
    }

    public final void a(String str, boolean z) {
        if (this.n) {
            return;
        }
        if (str == null) {
            str = "";
        }
        this.f = str;
        this.h = z;
        if (this.s > str.length()) {
            this.s = this.f.length();
        }
        if (this.r) {
            return;
        }
        run();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        this.r = false;
        if (this.n) {
            return;
        }
        int length = this.f.length();
        int i3 = this.s;
        boolean z = this.h;
        ArrayList arrayList = this.b;
        pc6 pc6Var = this.e;
        if (i3 >= length) {
            if (z) {
                this.n = true;
                pc6Var.c(d3i.g(this.f, false, arrayList));
                return;
            }
            return;
        }
        if (z) {
            i = i3;
            i2 = length;
        } else {
            i2 = length;
            while (i2 > this.s && !LocalTranslate.f(i2, this.f)) {
                i2--;
            }
            i = this.s;
            if (i2 <= i) {
                return;
            }
        }
        int min = Math.min(i2, Math.min(96, Math.max(10, (int) Math.ceil((i2 - i) / 4.0f))) + i);
        while (min < i2 && !LocalTranslate.f(min, this.f)) {
            min++;
        }
        this.s = min;
        if (min >= length && this.h) {
            this.n = true;
            pc6Var.c(d3i.g(this.f, false, arrayList));
            return;
        }
        try {
            pc6Var.e(d3i.e(this.a, d3i.g(this.f.substring(0, min), true, arrayList), this.c, this.d));
        } catch (Exception e) {
            xc4.g(e, true);
        }
        this.r = true;
        pm.i3(this, 30L);
    }
}

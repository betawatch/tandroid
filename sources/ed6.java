// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ed6 {
    public StringBuilder d;
    public String e;
    public String f;
    public char g;
    public StringBuilder h;
    public int a = 1;
    public final StringBuilder b = new StringBuilder();
    public final ArrayList c = new ArrayList();
    public boolean i = false;

    public final void a() {
        if (this.i) {
            String a = a84.a(this.f);
            StringBuilder sb = this.h;
            String a2 = sb != null ? a84.a(sb.toString()) : null;
            String str = this.e;
            dd6 dd6Var = new dd6();
            dd6Var.g = str;
            dd6Var.h = a;
            dd6Var.i = a2;
            this.c.add(dd6Var);
            this.d = null;
            this.i = false;
            this.e = null;
            this.f = null;
            this.h = null;
        }
    }
}

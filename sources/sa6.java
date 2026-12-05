// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class sa6 {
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
            String a = w64.a(this.f);
            StringBuilder sb = this.h;
            String a2 = sb != null ? w64.a(sb.toString()) : null;
            String str = this.e;
            ra6 ra6Var = new ra6();
            ra6Var.g = str;
            ra6Var.h = a;
            ra6Var.i = a2;
            this.c.add(ra6Var);
            this.d = null;
            this.i = false;
            this.e = null;
            this.f = null;
            this.h = null;
        }
    }
}

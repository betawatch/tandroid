// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class eh7 {
    public final oh7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final eh7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public eh7(mi4 mi4Var, oh7 oh7Var, int i, int i2, int i3, eh7 eh7Var, hlf hlfVar) {
        this.a = oh7Var;
        this.b = i;
        oh7 oh7Var2 = oh7.h;
        int i4 = (oh7Var == oh7Var2 || eh7Var == null) ? i2 : eh7Var.c;
        this.c = i4;
        this.d = i3;
        this.e = eh7Var;
        boolean z = false;
        int i5 = eh7Var != null ? eh7Var.f : 0;
        if ((oh7Var == oh7Var2 && eh7Var == null && i4 != 0) || (eh7Var != null && i4 != eh7Var.c)) {
            z = true;
        }
        i5 = (eh7Var == null || oh7Var != eh7Var.a || z) ? i5 + oh7Var.a(hlfVar) + 4 : i5;
        int ordinal = oh7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                i5 += i3 != 1 ? 11 : 6;
            } else if (ordinal == 4) {
                i5 += ((String) mi4Var.c).substring(i, i3 + i).getBytes(((nt3) mi4Var.d).a[i2].charset()).length << 3;
                if (z) {
                    i5 += 12;
                }
            } else if (ordinal == 6) {
                i5 += 13;
            }
        } else {
            i5 += i3 != 1 ? i3 == 2 ? 7 : 10 : 4;
        }
        this.f = i5;
    }
}

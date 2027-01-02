// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class cv4 {
    public final byte a;
    public final int b;
    public final String c;
    public final fu4 d;
    public fu4[] e;
    public int f;
    public int g = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public cv4(int i, int i2, String str, fu4 fu4Var, int i3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = fu4Var;
        this.e = new fu4[Math.max(1, i3)];
    }

    public final void a(fu4 fu4Var) {
        if (fu4Var.c && this.g < 0) {
            this.g = this.f;
        }
        int i = this.f;
        fu4[] fu4VarArr = this.e;
        if (i == fu4VarArr.length) {
            fu4VarArr = (fu4[]) Arrays.copyOf(fu4VarArr, i << 1);
            this.e = fu4VarArr;
        }
        int i2 = this.f;
        this.f = i2 + 1;
        fu4VarArr[i2] = fu4Var;
    }

    public final cu4 b(boolean z) {
        fu4[] fu4VarArr;
        int i;
        int i2;
        if (!z || (i = this.g) <= 0 || i >= (i2 = this.f)) {
            int i3 = this.f;
            fu4[] fu4VarArr2 = this.e;
            fu4VarArr = i3 == fu4VarArr2.length ? fu4VarArr2 : (fu4[]) Arrays.copyOf(fu4VarArr2, i3);
        } else {
            fu4[] fu4VarArr3 = this.e;
            fu4VarArr = ev4.e(fu4VarArr3, i, fu4VarArr3, i, i2);
        }
        return new cu4(this.a, this.b, this.c, this.d, fu4VarArr);
    }
}

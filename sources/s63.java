// default package

import java.io.IOException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class s63 extends IOException {
    public final int a;

    public s63(int i) {
        this.a = i;
    }

    public s63(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public s63(String str, int i) {
        super(str);
        this.a = i;
    }

    public s63(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}

// default package

import java.io.IOException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class o93 extends IOException {
    public final int a;

    public o93(int i) {
        this.a = i;
    }

    public o93(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public o93(String str, int i) {
        super(str);
        this.a = i;
    }

    public o93(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}

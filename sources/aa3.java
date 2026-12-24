// default package

import java.io.IOException;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class aa3 extends IOException {
    public final int a;

    public aa3(int i) {
        this.a = i;
    }

    public aa3(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public aa3(String str, int i) {
        super(str);
        this.a = i;
    }

    public aa3(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}

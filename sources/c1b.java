// default package

import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c1b {
    public String a;
    public String b;
    public String c;
    public CharSequence d;
    public b5c e;
    public kec f;
    public qzb g;
    public boolean h;
    public long i;
    public uzc j;
    public dsb k;
    public String l;
    public d m;
    public aw1 n;
    public boolean o;
    public ArrayList p;
    public ArrayList q;
    public n57 r;
    public bmf s;
    public float t;
    public float u;

    public final void a() {
        ArrayList arrayList = this.q;
        ArrayList arrayList2 = this.p;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            try {
                ((File) obj).delete();
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        arrayList2.clear();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            try {
                ((File) obj2).delete();
            } catch (Exception e2) {
                xc4.g(e2, true);
            }
        }
        arrayList.clear();
    }

    public final float b() {
        float f = this.m == null ? 0.9f : 1.0f;
        if (this.s == null) {
            return f * this.u;
        }
        return dja.z(this.u, 0.5f, this.t * 0.5f, f);
    }
}

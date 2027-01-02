// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tg2 implements Comparable {
    public final aia a;
    public final ComponentName b;

    public tg2(aia aiaVar, ComponentName componentName) {
        this.a = aiaVar;
        this.b = componentName;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.m - ((tg2) obj).a.m;
    }
}

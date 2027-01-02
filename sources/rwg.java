// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rwg implements Runnable {
    public final y1h a;
    public final e0h b;

    public rwg(y1h y1hVar, e0h e0hVar) {
        this.a = y1hVar;
        this.b = e0hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            e0h e0hVar = this.b;
            if (hxg.h.f(this.a, this, y1h.h(e0hVar))) {
                y1h.j(this.a);
            }
        }
    }
}

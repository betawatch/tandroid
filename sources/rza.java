// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rza {
    public woc a;
    public n57 b;

    public final int a() {
        woc wocVar = this.a;
        if (wocVar instanceof xoc) {
            return ((xoc) wocVar).forwards;
        }
        if (wocVar instanceof yoc) {
            return ((yoc) wocVar).forwards;
        }
        return 0;
    }

    public final int b() {
        woc wocVar = this.a;
        if (wocVar instanceof xoc) {
            return ((xoc) wocVar).msg_id;
        }
        if (wocVar instanceof yoc) {
            return ((yoc) wocVar).story_id;
        }
        return 0;
    }

    public final int c() {
        woc wocVar = this.a;
        if (wocVar instanceof xoc) {
            return ((xoc) wocVar).reactions;
        }
        if (wocVar instanceof yoc) {
            return ((yoc) wocVar).reactions;
        }
        return 0;
    }

    public final int d() {
        woc wocVar = this.a;
        if (wocVar instanceof xoc) {
            return ((xoc) wocVar).views;
        }
        if (wocVar instanceof yoc) {
            return ((yoc) wocVar).views;
        }
        return 0;
    }
}

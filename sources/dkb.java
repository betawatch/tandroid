// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dkb {
    public s5c a;
    public hh7 b;

    public final int a() {
        s5c s5cVar = this.a;
        if (s5cVar instanceof t5c) {
            return ((t5c) s5cVar).forwards;
        }
        if (s5cVar instanceof u5c) {
            return ((u5c) s5cVar).forwards;
        }
        return 0;
    }

    public final int b() {
        s5c s5cVar = this.a;
        if (s5cVar instanceof t5c) {
            return ((t5c) s5cVar).msg_id;
        }
        if (s5cVar instanceof u5c) {
            return ((u5c) s5cVar).story_id;
        }
        return 0;
    }

    public final int c() {
        s5c s5cVar = this.a;
        if (s5cVar instanceof t5c) {
            return ((t5c) s5cVar).reactions;
        }
        if (s5cVar instanceof u5c) {
            return ((u5c) s5cVar).reactions;
        }
        return 0;
    }

    public final int d() {
        s5c s5cVar = this.a;
        if (s5cVar instanceof t5c) {
            return ((t5c) s5cVar).views;
        }
        if (s5cVar instanceof u5c) {
            return ((u5c) s5cVar).views;
        }
        return 0;
    }
}

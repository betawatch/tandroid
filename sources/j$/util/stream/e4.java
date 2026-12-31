package j$.util.stream;

import j$.util.Spliterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class e4 extends x3 {
    public final /* synthetic */ byte h;

    public /* synthetic */ e4(byte b) {
        this.h = b;
    }

    @Override // j$.util.stream.x3
    public final s4 R() {
        switch (this.h) {
            case 0:
                return new w4();
            case 1:
                return new u4();
            case 2:
                return new x4();
            default:
                return new v4();
        }
    }

    @Override // j$.util.stream.x3, j$.util.stream.l8
    public final Object a(a aVar, Spliterator spliterator) {
        switch (this.h) {
            case 0:
                if (!e7.SIZED.n(aVar.f)) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!e7.SIZED.n(aVar.f)) {
                    break;
                } else {
                    break;
                }
            case 2:
                if (!e7.SIZED.n(aVar.f)) {
                    break;
                } else {
                    break;
                }
            default:
                if (!e7.SIZED.n(aVar.f)) {
                    break;
                } else {
                    break;
                }
        }
        return (Long) super.a(aVar, spliterator);
    }

    @Override // j$.util.stream.x3, j$.util.stream.l8
    public final Object b(a aVar, Spliterator spliterator) {
        switch (this.h) {
            case 0:
                if (!e7.SIZED.n(aVar.f)) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!e7.SIZED.n(aVar.f)) {
                    break;
                } else {
                    break;
                }
            case 2:
                if (!e7.SIZED.n(aVar.f)) {
                    break;
                } else {
                    break;
                }
            default:
                if (!e7.SIZED.n(aVar.f)) {
                    break;
                } else {
                    break;
                }
        }
        return (Long) super.b(aVar, spliterator);
    }

    @Override // j$.util.stream.x3, j$.util.stream.l8
    public final int c() {
        switch (this.h) {
        }
        return e7.r;
    }
}

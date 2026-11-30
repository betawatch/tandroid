// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class mp6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ MediaController b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ k97 h;
    public final /* synthetic */ a77 n;
    public final /* synthetic */ a77 r;
    public final /* synthetic */ TL_stories.StoryItem s;
    public final /* synthetic */ Object w;

    public /* synthetic */ mp6(MediaController mediaController, int i, int i2, long j, long j2, k97 k97Var, a77 a77Var, a77 a77Var2, TL_stories.StoryItem storyItem, u8a u8aVar) {
        this.b = mediaController;
        this.c = i;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = k97Var;
        this.n = a77Var;
        this.r = a77Var2;
        this.s = storyItem;
        this.w = u8aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String absolutePath;
        byte b = this.a;
        Object obj = this.w;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                this.b.N(this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, (u8a) obj);
                break;
            default:
                lu6 lu6Var = (lu6) obj;
                long j = this.e;
                long j2 = this.f;
                k97 k97Var = this.h;
                a77 a77Var = this.r;
                TL_stories.StoryItem storyItem = this.s;
                MediaController.l0(true);
                MediaController mediaController = this.b;
                mediaController.C1 = (byte) 0;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                mediaController.g1 = tL_document;
                mediaController.h1 = this.c;
                tL_document.dc_id = TLObject.FLAG_31;
                tL_document.id = lu6Var.e;
                int i = this.d;
                tL_document.user_id = wec.h(i).e();
                TLRPC.TL_document tL_document2 = mediaController.g1;
                tL_document2.mime_type = "audio/ogg";
                tL_document2.file_reference = new byte[0];
                qia.x();
                mediaController.k1 = new bq6(lu6Var.a);
                zc4.A(4).mkdirs();
                File file = mediaController.k1;
                Set set = t60.a;
                if (file != null && (absolutePath = file.getAbsolutePath()) != null) {
                    t60.a.add(absolutePath);
                }
                try {
                    mediaController.e1 = true;
                    mediaController.l1 = lu6Var.d;
                    mediaController.m1 = lu6Var.c;
                    mediaController.w1 = lu6Var.b;
                    mediaController.v1 = lu6Var.f;
                    mediaController.n1 = j;
                    mediaController.p1 = j2;
                    mediaController.q1 = k97Var;
                    a77 a77Var2 = this.n;
                    mediaController.o1 = a77Var2 == null ? 0L : a77.b2(mediaController.i1, a77Var2.k, false, false);
                    mediaController.i1 = i;
                    mediaController.r1 = a77Var;
                    mediaController.s1 = a77Var2;
                    mediaController.t1 = storyItem;
                    mediaController.u1 = mediaController.u1;
                    TLRPC.TL_document tL_document3 = mediaController.g1;
                    File file2 = mediaController.k1;
                    hl.d3(new ly4((Object) mediaController, (Object) file2, (Object) tL_document3, (Object) (file2.exists() ? MediaController.getWaveform(file2.getAbsolutePath()) : null), (Object) lu6Var, (byte) 20));
                    break;
                } catch (Exception e) {
                    ed4.g(e, true);
                    mediaController.g1 = null;
                    t60.b(mediaController.k1);
                    mediaController.k1.delete();
                    mediaController.k1 = null;
                    try {
                        mediaController.f1.release();
                        mediaController.f1 = null;
                    } catch (Exception e2) {
                        ed4.g(e2, true);
                    }
                    MediaController.l0(false);
                    hl.d3(new tb2((Object) mediaController, i, j, (byte) 2));
                }
                break;
        }
    }

    public /* synthetic */ mp6(MediaController mediaController, int i, lu6 lu6Var, int i2, long j, long j2, k97 k97Var, a77 a77Var, a77 a77Var2, TL_stories.StoryItem storyItem) {
        this.b = mediaController;
        this.c = i;
        this.w = lu6Var;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = k97Var;
        this.n = a77Var;
        this.r = a77Var2;
        this.s = storyItem;
    }
}

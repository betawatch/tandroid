// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class at6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ MediaController b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ bd7 h;
    public final /* synthetic */ pa7 n;
    public final /* synthetic */ pa7 r;
    public final /* synthetic */ TL_stories.StoryItem s;
    public final /* synthetic */ Object w;

    public /* synthetic */ at6(MediaController mediaController, int i, int i2, long j, long j2, bd7 bd7Var, pa7 pa7Var, pa7 pa7Var2, TL_stories.StoryItem storyItem, ada adaVar) {
        this.b = mediaController;
        this.c = i;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = bd7Var;
        this.n = pa7Var;
        this.r = pa7Var2;
        this.s = storyItem;
        this.w = adaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String absolutePath;
        byte b = this.a;
        Object obj = this.w;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                this.b.N(this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, (ada) obj);
                break;
            default:
                yx6 yx6Var = (yx6) obj;
                long j = this.e;
                long j2 = this.f;
                bd7 bd7Var = this.h;
                pa7 pa7Var = this.r;
                TL_stories.StoryItem storyItem = this.s;
                MediaController.l0(true);
                MediaController mediaController = this.b;
                mediaController.C1 = (byte) 0;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                mediaController.g1 = tL_document;
                mediaController.h1 = this.c;
                tL_document.dc_id = TLObject.FLAG_31;
                tL_document.id = yx6Var.e;
                int i = this.d;
                tL_document.user_id = njc.h(i).e();
                TLRPC.TL_document tL_document2 = mediaController.g1;
                tL_document2.mime_type = "audio/ogg";
                tL_document2.file_reference = new byte[0];
                bna.x();
                mediaController.k1 = new ot6(yx6Var.a);
                hf4.A(4).mkdirs();
                File file = mediaController.k1;
                Set set = b80.a;
                if (file != null && (absolutePath = file.getAbsolutePath()) != null) {
                    b80.a.add(absolutePath);
                }
                try {
                    mediaController.e1 = true;
                    mediaController.l1 = yx6Var.d;
                    mediaController.m1 = yx6Var.c;
                    mediaController.w1 = yx6Var.b;
                    mediaController.v1 = yx6Var.f;
                    mediaController.n1 = j;
                    mediaController.p1 = j2;
                    mediaController.q1 = bd7Var;
                    pa7 pa7Var2 = this.n;
                    mediaController.o1 = pa7Var2 == null ? 0L : pa7.c2(mediaController.i1, pa7Var2.k, false, false);
                    mediaController.i1 = i;
                    mediaController.r1 = pa7Var;
                    mediaController.s1 = pa7Var2;
                    mediaController.t1 = storyItem;
                    mediaController.u1 = mediaController.u1;
                    TLRPC.TL_document tL_document3 = mediaController.g1;
                    File file2 = mediaController.k1;
                    bm.f3(new v15((Object) mediaController, (Object) file2, (Object) tL_document3, (Object) (file2.exists() ? MediaController.getWaveform(file2.getAbsolutePath()) : null), (Object) yx6Var, (byte) 20));
                    break;
                } catch (Exception e) {
                    mf4.g(e, true);
                    mediaController.g1 = null;
                    b80.b(mediaController.k1);
                    mediaController.k1.delete();
                    mediaController.k1 = null;
                    try {
                        mediaController.f1.release();
                        mediaController.f1 = null;
                    } catch (Exception e2) {
                        mf4.g(e2, true);
                    }
                    MediaController.l0(false);
                    bm.f3(new id2((Object) mediaController, i, j, (byte) 2));
                }
                break;
        }
    }

    public /* synthetic */ at6(MediaController mediaController, int i, yx6 yx6Var, int i2, long j, long j2, bd7 bd7Var, pa7 pa7Var, pa7 pa7Var2, TL_stories.StoryItem storyItem) {
        this.b = mediaController;
        this.c = i;
        this.w = yx6Var;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = bd7Var;
        this.n = pa7Var;
        this.r = pa7Var2;
        this.s = storyItem;
    }
}

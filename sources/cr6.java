// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class cr6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ MediaController b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ db7 h;
    public final /* synthetic */ s87 n;
    public final /* synthetic */ s87 r;
    public final /* synthetic */ TL_stories.StoryItem s;
    public final /* synthetic */ Object w;

    public /* synthetic */ cr6(MediaController mediaController, int i, int i2, long j, long j2, db7 db7Var, s87 s87Var, s87 s87Var2, TL_stories.StoryItem storyItem, maa maaVar) {
        this.b = mediaController;
        this.c = i;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = db7Var;
        this.n = s87Var;
        this.r = s87Var2;
        this.s = storyItem;
        this.w = maaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String absolutePath;
        byte b = this.a;
        Object obj = this.w;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                this.b.M(this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, (maa) obj);
                break;
            default:
                bw6 bw6Var = (bw6) obj;
                long j = this.e;
                long j2 = this.f;
                db7 db7Var = this.h;
                s87 s87Var = this.r;
                TL_stories.StoryItem storyItem = this.s;
                MediaController.k0(true);
                MediaController mediaController = this.b;
                mediaController.C1 = (byte) 0;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                mediaController.g1 = tL_document;
                mediaController.h1 = this.c;
                tL_document.dc_id = TLObject.FLAG_31;
                tL_document.id = bw6Var.e;
                int i = this.d;
                tL_document.user_id = xgc.h(i).e();
                TLRPC.TL_document tL_document2 = mediaController.g1;
                tL_document2.mime_type = "audio/ogg";
                tL_document2.file_reference = new byte[0];
                lka.x();
                mediaController.k1 = new rr6(bw6Var.a);
                pe4.A(4).mkdirs();
                File file = mediaController.k1;
                Set set = q70.a;
                if (file != null && (absolutePath = file.getAbsolutePath()) != null) {
                    q70.a.add(absolutePath);
                }
                try {
                    mediaController.e1 = true;
                    mediaController.l1 = bw6Var.d;
                    mediaController.m1 = bw6Var.c;
                    mediaController.w1 = bw6Var.b;
                    mediaController.v1 = bw6Var.f;
                    mediaController.n1 = j;
                    mediaController.p1 = j2;
                    mediaController.q1 = db7Var;
                    s87 s87Var2 = this.n;
                    mediaController.o1 = s87Var2 == null ? 0L : s87.b2(mediaController.i1, s87Var2.k, false, false);
                    mediaController.i1 = i;
                    mediaController.r1 = s87Var;
                    mediaController.s1 = s87Var2;
                    mediaController.t1 = storyItem;
                    mediaController.u1 = mediaController.u1;
                    TLRPC.TL_document tL_document3 = mediaController.g1;
                    File file2 = mediaController.k1;
                    ol.d3(new b05((Object) mediaController, (Object) file2, (Object) tL_document3, (Object) (file2.exists() ? MediaController.getWaveform(file2.getAbsolutePath()) : null), (Object) bw6Var, (byte) 20));
                    break;
                } catch (Exception e) {
                    ue4.g(e, true);
                    mediaController.g1 = null;
                    q70.b(mediaController.k1);
                    mediaController.k1.delete();
                    mediaController.k1 = null;
                    try {
                        mediaController.f1.release();
                        mediaController.f1 = null;
                    } catch (Exception e2) {
                        ue4.g(e2, true);
                    }
                    MediaController.k0(false);
                    ol.d3(new yc2((Object) mediaController, i, j, (byte) 2));
                }
                break;
        }
    }

    public /* synthetic */ cr6(MediaController mediaController, int i, bw6 bw6Var, int i2, long j, long j2, db7 db7Var, s87 s87Var, s87 s87Var2, TL_stories.StoryItem storyItem) {
        this.b = mediaController;
        this.c = i;
        this.w = bw6Var;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = db7Var;
        this.n = s87Var;
        this.r = s87Var2;
        this.s = storyItem;
    }
}

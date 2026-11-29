// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class dp6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ MediaController b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ e97 h;
    public final /* synthetic */ s67 n;
    public final /* synthetic */ s67 r;
    public final /* synthetic */ TL_stories.StoryItem s;
    public final /* synthetic */ Object w;

    public /* synthetic */ dp6(MediaController mediaController, int i, int i2, long j, long j2, e97 e97Var, s67 s67Var, s67 s67Var2, TL_stories.StoryItem storyItem, u7a u7aVar) {
        this.b = mediaController;
        this.c = i;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = e97Var;
        this.n = s67Var;
        this.r = s67Var2;
        this.s = storyItem;
        this.w = u7aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String absolutePath;
        byte b = this.a;
        Object obj = this.w;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                this.b.N(this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, (u7a) obj);
                break;
            default:
                du6 du6Var = (du6) obj;
                long j = this.e;
                long j2 = this.f;
                e97 e97Var = this.h;
                s67 s67Var = this.r;
                TL_stories.StoryItem storyItem = this.s;
                MediaController.l0(true);
                MediaController mediaController = this.b;
                mediaController.C1 = (byte) 0;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                mediaController.g1 = tL_document;
                mediaController.h1 = this.c;
                tL_document.dc_id = TLObject.FLAG_31;
                tL_document.id = du6Var.e;
                int i = this.d;
                tL_document.user_id = aec.h(i).e();
                TLRPC.TL_document tL_document2 = mediaController.g1;
                tL_document2.mime_type = "audio/ogg";
                tL_document2.file_reference = new byte[0];
                rha.x();
                mediaController.k1 = new sp6(du6Var.a);
                ad4.z(4).mkdirs();
                File file = mediaController.k1;
                Set set = t70.a;
                if (file != null && (absolutePath = file.getAbsolutePath()) != null) {
                    t70.a.add(absolutePath);
                }
                try {
                    mediaController.e1 = true;
                    mediaController.l1 = du6Var.d;
                    mediaController.m1 = du6Var.c;
                    mediaController.w1 = du6Var.b;
                    mediaController.v1 = du6Var.f;
                    mediaController.n1 = j;
                    mediaController.p1 = j2;
                    mediaController.q1 = e97Var;
                    s67 s67Var2 = this.n;
                    mediaController.o1 = s67Var2 == null ? 0L : s67.b2(mediaController.i1, s67Var2.k, false, false);
                    mediaController.i1 = i;
                    mediaController.r1 = s67Var;
                    mediaController.s1 = s67Var2;
                    mediaController.t1 = storyItem;
                    mediaController.u1 = mediaController.u1;
                    TLRPC.TL_document tL_document3 = mediaController.g1;
                    File file2 = mediaController.k1;
                    hm.c3(new my4((Object) mediaController, (Object) file2, (Object) tL_document3, (Object) (file2.exists() ? MediaController.getWaveform(file2.getAbsolutePath()) : null), (Object) du6Var, (byte) 20));
                    break;
                } catch (Exception e) {
                    fd4.g(e, true);
                    mediaController.g1 = null;
                    t70.b(mediaController.k1);
                    mediaController.k1.delete();
                    mediaController.k1 = null;
                    try {
                        mediaController.f1.release();
                        mediaController.f1 = null;
                    } catch (Exception e2) {
                        fd4.g(e2, true);
                    }
                    MediaController.l0(false);
                    hm.c3(new pc2((Object) mediaController, i, j, (byte) 2));
                }
                break;
        }
    }

    public /* synthetic */ dp6(MediaController mediaController, int i, du6 du6Var, int i2, long j, long j2, e97 e97Var, s67 s67Var, s67 s67Var2, TL_stories.StoryItem storyItem) {
        this.b = mediaController;
        this.c = i;
        this.w = du6Var;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = e97Var;
        this.n = s67Var;
        this.r = s67Var2;
        this.s = storyItem;
    }
}

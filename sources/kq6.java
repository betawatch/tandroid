// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class kq6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ MediaController b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ la7 h;
    public final /* synthetic */ a87 n;
    public final /* synthetic */ a87 r;
    public final /* synthetic */ TL_stories.StoryItem s;
    public final /* synthetic */ Object w;

    public /* synthetic */ kq6(MediaController mediaController, int i, int i2, long j, long j2, la7 la7Var, a87 a87Var, a87 a87Var2, TL_stories.StoryItem storyItem, x9a x9aVar) {
        this.b = mediaController;
        this.c = i;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = la7Var;
        this.n = a87Var;
        this.r = a87Var2;
        this.s = storyItem;
        this.w = x9aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String absolutePath;
        byte b = this.a;
        Object obj = this.w;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                this.b.N(this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, (x9a) obj);
                break;
            default:
                jv6 jv6Var = (jv6) obj;
                long j = this.e;
                long j2 = this.f;
                la7 la7Var = this.h;
                a87 a87Var = this.r;
                TL_stories.StoryItem storyItem = this.s;
                MediaController.l0(true);
                MediaController mediaController = this.b;
                mediaController.C1 = (byte) 0;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                mediaController.g1 = tL_document;
                mediaController.h1 = this.c;
                tL_document.dc_id = TLObject.FLAG_31;
                tL_document.id = jv6Var.e;
                int i = this.d;
                tL_document.user_id = bgc.h(i).e();
                TLRPC.TL_document tL_document2 = mediaController.g1;
                tL_document2.mime_type = "audio/ogg";
                tL_document2.file_reference = new byte[0];
                vja.x();
                mediaController.k1 = new zq6(jv6Var.a);
                vd4.A(4).mkdirs();
                File file = mediaController.k1;
                Set set = d70.a;
                if (file != null && (absolutePath = file.getAbsolutePath()) != null) {
                    d70.a.add(absolutePath);
                }
                try {
                    mediaController.e1 = true;
                    mediaController.l1 = jv6Var.d;
                    mediaController.m1 = jv6Var.c;
                    mediaController.w1 = jv6Var.b;
                    mediaController.v1 = jv6Var.f;
                    mediaController.n1 = j;
                    mediaController.p1 = j2;
                    mediaController.q1 = la7Var;
                    a87 a87Var2 = this.n;
                    mediaController.o1 = a87Var2 == null ? 0L : a87.b2(mediaController.i1, a87Var2.k, false, false);
                    mediaController.i1 = i;
                    mediaController.r1 = a87Var;
                    mediaController.s1 = a87Var2;
                    mediaController.t1 = storyItem;
                    mediaController.u1 = mediaController.u1;
                    TLRPC.TL_document tL_document3 = mediaController.g1;
                    File file2 = mediaController.k1;
                    gl.d3(new iz4((Object) mediaController, (Object) file2, (Object) tL_document3, (Object) (file2.exists() ? MediaController.getWaveform(file2.getAbsolutePath()) : null), (Object) jv6Var, (byte) 20));
                    break;
                } catch (Exception e) {
                    ae4.g(e, true);
                    mediaController.g1 = null;
                    d70.b(mediaController.k1);
                    mediaController.k1.delete();
                    mediaController.k1 = null;
                    try {
                        mediaController.f1.release();
                        mediaController.f1 = null;
                    } catch (Exception e2) {
                        ae4.g(e2, true);
                    }
                    MediaController.l0(false);
                    gl.d3(new mc2((Object) mediaController, i, j, (byte) 2));
                }
                break;
        }
    }

    public /* synthetic */ kq6(MediaController mediaController, int i, jv6 jv6Var, int i2, long j, long j2, la7 la7Var, a87 a87Var, a87 a87Var2, TL_stories.StoryItem storyItem) {
        this.b = mediaController;
        this.c = i;
        this.w = jv6Var;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = la7Var;
        this.n = a87Var;
        this.r = a87Var2;
        this.s = storyItem;
    }
}

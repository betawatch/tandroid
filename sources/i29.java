// default package

import android.graphics.RectF;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class i29 {
    public final int a;
    public final ImageReceiver b;
    public int c;
    public boolean d;
    public float e;
    public final zm f;
    public final zm g;
    public final zm h;
    public float i;
    public float j;
    public float k;
    public final boolean l;
    public final RectF m;
    public final RectF n;

    public i29(ProfileStoriesView profileStoriesView, TL_stories.StoryItem storyItem) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.PhotoSize> arrayList;
        uc0 uc0Var = new uc0((nvb) null);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        this.c = 0;
        this.d = false;
        this.e = 1.0f;
        n63 n63Var = n63.h;
        this.f = new zm(420L, profileStoriesView, n63Var);
        this.g = new zm(420L, profileStoriesView, n63Var);
        this.h = new zm(420L, profileStoriesView, n63Var);
        this.m = new RectF();
        this.n = new RectF();
        this.a = storyItem.id;
        imageReceiver.q0(ul.M(200.0f));
        imageReceiver.p0(profileStoriesView);
        this.l = storyItem.media instanceof TLRPC.TL_messageMediaVideoStream;
        if (profileStoriesView.y) {
            imageReceiver.I();
        }
        n55[] n55VarArr = meb.a;
        TLRPC.MessageMedia messageMedia = storyItem.media;
        if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
            TLObject b2 = qh7.s1(imageReceiver.d).b2(storyItem.dialogId);
            uc0Var.k(b2);
            imageReceiver.U(b2, uc0Var, null);
            return;
        }
        if (messageMedia != null) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                imageReceiver.Z(sr5.c(df4.x(document.thumbs, ul.M(25.0f), false, null, true), storyItem.media.document), "25_25", null, null, rr5.i(storyItem.media.document.thumbs), 0L, null, storyItem, 0);
                return;
            }
            photo = messageMedia.photo;
        } else {
            photo = null;
        }
        if (photo == null || (arrayList = photo.sizes) == null) {
            imageReceiver.f();
        } else {
            imageReceiver.Y(null, null, sr5.i(df4.x(arrayList, ul.M(25.0f), false, null, true), photo), "25_25", null, null, rr5.i(photo.sizes), 0L, null, storyItem, 0);
        }
    }
}

// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class odb extends TL_stories.StoryItem {
    public final qdb a;

    public odb(qdb qdbVar, long j, mrb mrbVar) {
        this.a = qdbVar;
        this.dialogId = j;
        TLRPC.MessageMedia messageMedia = mrbVar.media;
        this.media = messageMedia;
        TLRPC.Document document = messageMedia.document;
        if (document != null) {
            document.date = mrbVar.date;
            return;
        }
        TLRPC.Photo photo = messageMedia.photo;
        if (photo != null) {
            photo.date = mrbVar.date;
        }
    }
}

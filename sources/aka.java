// default package

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class aka {
    public final ImageReceiver a;
    public int b;
    public StaticLayout c;
    public final TextPaint d;
    public ala e;
    public final /* synthetic */ bka f;

    public aka(bka bkaVar) {
        this.f = bkaVar;
        ImageReceiver imageReceiver = new ImageReceiver(bkaVar);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        imageReceiver.C1 = true;
        imageReceiver.p0(cm.M(6.0f));
        textPaint.setColor(-1);
        textPaint.setTextSize(cm.M(13.0f));
    }

    public final void a(int i) {
        bka bkaVar = this.f;
        ArrayList arrayList = bkaVar.I;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        this.e = (ala) arrayList.get(i);
        boolean z = bkaVar.w;
        ImageReceiver imageReceiver = this.a;
        if (z) {
            imageReceiver.H();
        }
        ala alaVar = this.e;
        TL_stories.StoryItem storyItem = alaVar.a;
        if (storyItem != null) {
            mob.x(imageReceiver, storyItem);
        } else {
            unb unbVar = alaVar.b;
            ac5[] ac5VarArr = mob.a;
            if (unbVar.c.K) {
                imageReceiver.Y(qy5.g(unbVar.f), "320_180", null, null, null, 0L, null, null, 0);
            } else {
                imageReceiver.Y(qy5.g(unbVar.e), "320_180", null, null, null, 0L, null, null, 0);
            }
        }
        b();
    }

    public final void b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_stories.StoryItem storyItem = this.e.a;
        if (storyItem != null) {
            bka.a(spannableStringBuilder, storyItem.views, false);
        }
        if (spannableStringBuilder.length() == 0) {
            this.c = null;
            return;
        }
        bka bkaVar = this.f;
        int i = (int) (bkaVar.N + 1.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextPaint textPaint = this.d;
        StaticLayout c = gib.c(spannableStringBuilder, textPaint, i, alignment, 0.0f, null, ConnectionsManager.DEFAULT_DATACENTER_ID, 1, true);
        this.c = c;
        if (c.getLineCount() > 1) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("");
            bka.a(spannableStringBuilder2, this.e.a.views, true);
            this.c = gib.c(spannableStringBuilder2, textPaint, (int) (bkaVar.N + 1.0f), alignment, 0.0f, null, ConnectionsManager.DEFAULT_DATACENTER_ID, 2, true);
        }
    }
}

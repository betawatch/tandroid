// default package

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class b8a {
    public final ImageReceiver a;
    public int b;
    public StaticLayout c;
    public final TextPaint d;
    public a9a e;
    public final /* synthetic */ c8a f;

    public b8a(c8a c8aVar) {
        this.f = c8aVar;
        ImageReceiver imageReceiver = new ImageReceiver(c8aVar);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        imageReceiver.A1 = true;
        imageReceiver.q0(gl.M(6.0f));
        textPaint.setColor(-1);
        textPaint.setTextSize(gl.M(13.0f));
    }

    public final void a(int i) {
        c8a c8aVar = this.f;
        ArrayList arrayList = c8aVar.F;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        this.e = (a9a) arrayList.get(i);
        boolean z = c8aVar.w;
        ImageReceiver imageReceiver = this.a;
        if (z) {
            imageReceiver.I();
        }
        a9a a9aVar = this.e;
        TL_stories.StoryItem storyItem = a9aVar.a;
        if (storyItem != null) {
            tbb.x(imageReceiver, storyItem);
        } else {
            cbb cbbVar = a9aVar.b;
            e45[] e45VarArr = tbb.a;
            if (cbbVar.c.K) {
                imageReceiver.Z(jq5.g(cbbVar.f), "320_180", null, null, null, 0L, null, null, 0);
            } else {
                imageReceiver.Z(jq5.g(cbbVar.e), "320_180", null, null, null, 0L, null, null, 0);
            }
        }
        b();
    }

    public final void b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_stories.StoryItem storyItem = this.e.a;
        if (storyItem != null) {
            c8a.a(spannableStringBuilder, storyItem.views, false);
        }
        if (spannableStringBuilder.length() == 0) {
            this.c = null;
            return;
        }
        c8a c8aVar = this.f;
        int i = (int) (c8aVar.K + 1.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextPaint textPaint = this.d;
        StaticLayout c = m5b.c(spannableStringBuilder, textPaint, i, alignment, 0.0f, null, ConnectionsManager.DEFAULT_DATACENTER_ID, 1, true);
        this.c = c;
        if (c.getLineCount() > 1) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("");
            c8a.a(spannableStringBuilder2, this.e.a.views, true);
            this.c = m5b.c(spannableStringBuilder2, textPaint, (int) (c8aVar.K + 1.0f), alignment, 0.0f, null, ConnectionsManager.DEFAULT_DATACENTER_ID, 2, true);
        }
    }
}

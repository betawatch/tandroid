// default package

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class r2a {
    public final ImageReceiver a;
    public int b;
    public StaticLayout c;
    public final TextPaint d;
    public o3a e;
    public final /* synthetic */ s2a f;

    public r2a(s2a s2aVar) {
        this.f = s2aVar;
        ImageReceiver imageReceiver = new ImageReceiver(s2aVar);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        imageReceiver.C1 = true;
        imageReceiver.o0(pm.M(6.0f));
        textPaint.setColor(-1);
        textPaint.setTextSize(pm.M(13.0f));
    }

    public final void a(int i) {
        s2a s2aVar = this.f;
        ArrayList arrayList = s2aVar.I;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        this.e = (o3a) arrayList.get(i);
        boolean z = s2aVar.w;
        ImageReceiver imageReceiver = this.a;
        if (z) {
            imageReceiver.H();
        }
        o3a o3aVar = this.e;
        i0d i0dVar = o3aVar.a;
        if (i0dVar != null) {
            c4b.x(imageReceiver, i0dVar);
        } else {
            n3b n3bVar = o3aVar.b;
            k45[] k45VarArr = c4b.a;
            if (n3bVar.c.K) {
                imageReceiver.X(vo5.g(n3bVar.f), "320_180", null, null, null, 0L, null, null, 0);
            } else {
                imageReceiver.X(vo5.g(n3bVar.e), "320_180", null, null, null, 0L, null, null, 0);
            }
        }
        b();
    }

    public final void b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        i0d i0dVar = this.e.a;
        if (i0dVar != null) {
            s2a.a(spannableStringBuilder, i0dVar.views, false);
        }
        if (spannableStringBuilder.length() == 0) {
            this.c = null;
            return;
        }
        s2a s2aVar = this.f;
        int i = (int) (s2aVar.N + 1.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextPaint textPaint = this.d;
        StaticLayout c = pya.c(spannableStringBuilder, textPaint, i, alignment, 0.0f, null, ConnectionsManager.DEFAULT_DATACENTER_ID, 1, true);
        this.c = c;
        if (c.getLineCount() > 1) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("");
            s2a.a(spannableStringBuilder2, this.e.a.views, true);
            this.c = pya.c(spannableStringBuilder2, textPaint, (int) (s2aVar.N + 1.0f), alignment, 0.0f, null, ConnectionsManager.DEFAULT_DATACENTER_ID, 2, true);
        }
    }
}

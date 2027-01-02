// default package

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class m10 extends ContentObserver {
    public final ContentResolver a;
    public final Uri b;
    public final /* synthetic */ n10 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m10(n10 n10Var, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.c = n10Var;
        this.a = contentResolver;
        this.b = uri;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.c.q();
    }
}

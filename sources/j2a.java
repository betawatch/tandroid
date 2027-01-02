// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class j2a implements View.OnKeyListener {
    public boolean a;
    public final /* synthetic */ HashSet b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ m2a d;

    public j2a(m2a m2aVar, HashSet hashSet, Runnable runnable) {
        this.d = m2aVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        m2a m2aVar = this.d;
        ArrayList arrayList = m2aVar.e;
        if (i == 67) {
            if (keyEvent.getAction() == 0) {
                this.a = m2aVar.b.length() == 0;
                return false;
            }
            if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                m2aVar.a((we5) b50.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}

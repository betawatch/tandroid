// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class n87 extends to9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final /* synthetic */ o87 r;

    public n87(o87 o87Var) {
        this.r = o87Var;
        Context context = o87Var.n;
        this.d = LayoutInflater.from(context);
        this.e = k1h.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = k1h.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = k1h.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = k1h.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        o87 o87Var = this.r;
        arrayList.add(new l87(o87Var.n.getString(R.string.mr_chooser_title)));
        ArrayList arrayList2 = o87Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new l87((l97) obj));
        }
        f();
    }

    @Override // to9
    public final int b() {
        return this.c.size();
    }

    @Override // to9
    public final int d(int i) {
        return ((l87) this.c.get(i)).b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r1 != null) goto L25;
     */
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
        Drawable createFromStream;
        int d = d(i);
        l87 l87Var = (l87) this.c.get(i);
        byte b = 1;
        if (d == 1) {
            ((k87) pp9Var).v.setText(l87Var.a.toString());
            return;
        }
        if (d != 2) {
            Log.w("RecyclerAdapter", "Cannot bind item to ViewHolder because of wrong view type");
            return;
        }
        m87 m87Var = (m87) pp9Var;
        l97 l97Var = (l97) l87Var.a;
        View view = m87Var.v;
        view.setVisibility(0);
        m87Var.x.setVisibility(4);
        view.setOnClickListener(new ni3(m87Var, l97Var, b));
        m87Var.y.setText(l97Var.d);
        ImageView imageView = m87Var.w;
        n87 n87Var = m87Var.z;
        Uri uri = l97Var.f;
        if (uri != null) {
            try {
                createFromStream = Drawable.createFromStream(n87Var.r.n.getContentResolver().openInputStream(uri), null);
            } catch (IOException e) {
                Log.w("RecyclerAdapter", "Failed to load " + uri, e);
            }
        }
        int i2 = l97Var.n;
        createFromStream = i2 != 1 ? i2 != 2 ? l97Var.e() ? n87Var.n : n87Var.e : n87Var.h : n87Var.f;
        imageView.setImageDrawable(createFromStream);
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new m87(this, layoutInflater.inflate(R.layout.mr_picker_route_item, viewGroup, false));
            }
            dld.a();
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.mr_picker_header_item, viewGroup, false);
        k87 k87Var = new k87(inflate);
        k87Var.v = (TextView) inflate.findViewById(R.id.mr_picker_header_name);
        return k87Var;
    }
}

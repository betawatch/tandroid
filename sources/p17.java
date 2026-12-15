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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class p17 extends jg9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final /* synthetic */ q17 r;

    public p17(q17 q17Var) {
        this.r = q17Var;
        Context context = q17Var.n;
        this.d = LayoutInflater.from(context);
        this.e = v4f.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = v4f.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = v4f.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = v4f.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        q17 q17Var = this.r;
        arrayList.add(new n17(q17Var.n.getString(R.string.mr_chooser_title)));
        ArrayList arrayList2 = q17Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new n17((n27) obj));
        }
        f();
    }

    @Override // jg9
    public final int b() {
        return this.c.size();
    }

    @Override // jg9
    public final int d(int i) {
        return ((n17) this.c.get(i)).b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r1 != null) goto L25;
     */
    @Override // jg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(fh9 fh9Var, int i) {
        Drawable createFromStream;
        int d = d(i);
        n17 n17Var = (n17) this.c.get(i);
        byte b = 1;
        if (d == 1) {
            ((m17) fh9Var).v.setText(n17Var.a.toString());
            return;
        }
        if (d != 2) {
            Log.w("RecyclerAdapter", "Cannot bind item to ViewHolder because of wrong view type");
            return;
        }
        o17 o17Var = (o17) fh9Var;
        n27 n27Var = (n27) n17Var.a;
        View view = o17Var.v;
        view.setVisibility(0);
        o17Var.x.setVisibility(4);
        view.setOnClickListener(new tf3(o17Var, n27Var, b));
        o17Var.y.setText(n27Var.d);
        ImageView imageView = o17Var.w;
        p17 p17Var = o17Var.z;
        Uri uri = n27Var.f;
        if (uri != null) {
            try {
                createFromStream = Drawable.createFromStream(p17Var.r.n.getContentResolver().openInputStream(uri), null);
            } catch (IOException e) {
                Log.w("RecyclerAdapter", "Failed to load " + uri, e);
            }
        }
        int i2 = n27Var.n;
        createFromStream = i2 != 1 ? i2 != 2 ? n27Var.e() ? p17Var.n : p17Var.e : p17Var.h : p17Var.f;
        imageView.setImageDrawable(createFromStream);
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new o17(this, layoutInflater.inflate(R.layout.mr_picker_route_item, viewGroup, false));
            }
            trb.a();
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.mr_picker_header_item, viewGroup, false);
        m17 m17Var = new m17(inflate);
        m17Var.v = (TextView) inflate.findViewById(R.id.mr_picker_header_name);
        return m17Var;
    }
}

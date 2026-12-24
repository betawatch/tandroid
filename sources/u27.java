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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class u27 extends gi9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final /* synthetic */ v27 r;

    public u27(v27 v27Var) {
        this.r = v27Var;
        Context context = v27Var.n;
        this.d = LayoutInflater.from(context);
        this.e = e8f.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = e8f.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = e8f.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = e8f.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        v27 v27Var = this.r;
        arrayList.add(new s27(v27Var.n.getString(R.string.mr_chooser_title)));
        ArrayList arrayList2 = v27Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new s27((s37) obj));
        }
        f();
    }

    @Override // gi9
    public final int b() {
        return this.c.size();
    }

    @Override // gi9
    public final int d(int i) {
        return ((s27) this.c.get(i)).b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r1 != null) goto L25;
     */
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
        Drawable createFromStream;
        int d = d(i);
        s27 s27Var = (s27) this.c.get(i);
        byte b = 1;
        if (d == 1) {
            ((r27) cj9Var).v.setText(s27Var.a.toString());
            return;
        }
        if (d != 2) {
            Log.w("RecyclerAdapter", "Cannot bind item to ViewHolder because of wrong view type");
            return;
        }
        t27 t27Var = (t27) cj9Var;
        s37 s37Var = (s37) s27Var.a;
        View view = t27Var.v;
        view.setVisibility(0);
        t27Var.x.setVisibility(4);
        view.setOnClickListener(new qf3(t27Var, s37Var, b));
        t27Var.y.setText(s37Var.d);
        ImageView imageView = t27Var.w;
        u27 u27Var = t27Var.z;
        Uri uri = s37Var.f;
        if (uri != null) {
            try {
                createFromStream = Drawable.createFromStream(u27Var.r.n.getContentResolver().openInputStream(uri), null);
            } catch (IOException e) {
                Log.w("RecyclerAdapter", "Failed to load " + uri, e);
            }
        }
        int i2 = s37Var.n;
        createFromStream = i2 != 1 ? i2 != 2 ? s37Var.e() ? u27Var.n : u27Var.e : u27Var.h : u27Var.f;
        imageView.setImageDrawable(createFromStream);
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new t27(this, layoutInflater.inflate(R.layout.mr_picker_route_item, viewGroup, false));
            }
            cub.a();
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.mr_picker_header_item, viewGroup, false);
        r27 r27Var = new r27(inflate);
        r27Var.v = (TextView) inflate.findViewById(R.id.mr_picker_header_name);
        return r27Var;
    }
}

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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class gz6 extends rc9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final /* synthetic */ hz6 r;

    public gz6(hz6 hz6Var) {
        this.r = hz6Var;
        Context context = hz6Var.n;
        this.d = LayoutInflater.from(context);
        this.e = i0f.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = i0f.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = i0f.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = i0f.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        hz6 hz6Var = this.r;
        arrayList.add(new ez6(hz6Var.n.getString(R.string.mr_chooser_title)));
        ArrayList arrayList2 = hz6Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new ez6((f07) obj));
        }
        f();
    }

    @Override // rc9
    public final int b() {
        return this.c.size();
    }

    @Override // rc9
    public final int d(int i) {
        return ((ez6) this.c.get(i)).b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r1 != null) goto L25;
     */
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(od9 od9Var, int i) {
        Drawable createFromStream;
        int d = d(i);
        ez6 ez6Var = (ez6) this.c.get(i);
        byte b = 1;
        if (d == 1) {
            ((dz6) od9Var).v.setText(ez6Var.a.toString());
            return;
        }
        if (d != 2) {
            Log.w("RecyclerAdapter", "Cannot bind item to ViewHolder because of wrong view type");
            return;
        }
        fz6 fz6Var = (fz6) od9Var;
        f07 f07Var = (f07) ez6Var.a;
        View view = fz6Var.v;
        view.setVisibility(0);
        fz6Var.x.setVisibility(4);
        view.setOnClickListener(new xe3(fz6Var, f07Var, b));
        fz6Var.y.setText(f07Var.d);
        ImageView imageView = fz6Var.w;
        gz6 gz6Var = fz6Var.z;
        Uri uri = f07Var.f;
        if (uri != null) {
            try {
                createFromStream = Drawable.createFromStream(gz6Var.r.n.getContentResolver().openInputStream(uri), null);
            } catch (IOException e) {
                Log.w("RecyclerAdapter", "Failed to load " + uri, e);
            }
        }
        int i2 = f07Var.n;
        createFromStream = i2 != 1 ? i2 != 2 ? f07Var.e() ? gz6Var.n : gz6Var.e : gz6Var.h : gz6Var.f;
        imageView.setImageDrawable(createFromStream);
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new fz6(this, layoutInflater.inflate(R.layout.mr_picker_route_item, viewGroup, false));
            }
            jnb.c();
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.mr_picker_header_item, viewGroup, false);
        dz6 dz6Var = new dz6(inflate);
        dz6Var.v = (TextView) inflate.findViewById(R.id.mr_picker_header_name);
        return dz6Var;
    }
}

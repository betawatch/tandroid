// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class uv3 implements ActionMode.Callback {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public uv3(mte mteVar) {
        this.a = (byte) 1;
        this.c = mteVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        boolean z;
        rf6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        if (((mte) this.c).k0 != null) {
            if (((String) this.b) != null && !mi9.j0().contains((String) this.b)) {
                z = true;
                findItem.setVisible(z);
            }
            Pattern pattern = t26.a;
        }
        z = false;
        findItem.setVisible(z);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((xv3) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                mte mteVar = (mte) obj;
                ocb ocbVar = mteVar.m0;
                if (mteVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (mteVar.w() && mteVar.a()) {
                            if (!mteVar.B()) {
                                CharSequence q = mteVar.q();
                                if (q != null) {
                                    pm.g(q);
                                }
                            }
                            mteVar.t();
                            mteVar.e(true);
                            oci ociVar = mteVar.D;
                            if (ociVar != null) {
                                ociVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!mteVar.I() && (r = mteVar.r(mteVar.W, false)) != null) {
                            mteVar.u = 0;
                            mteVar.v = r.length();
                            mteVar.t();
                            mteVar.v();
                            pm.r(ocbVar);
                            pm.h3(ocbVar);
                        }
                    } else if (itemId == 3) {
                        if (mteVar.k0 != null) {
                            String language = rf6.D0().y.getLanguage();
                            ju juVar = mteVar.k0;
                            CharSequence q2 = mteVar.q();
                            String str = (String) this.b;
                            ocb ocbVar2 = new ocb(this, (byte) 15);
                            l lVar = juVar.a;
                            paf.R0(lVar.P, lVar.Q, str, language, q2, null, ocbVar2);
                        }
                        mteVar.t();
                    } else if (itemId == R.id.menu_quote) {
                        if (mteVar.w()) {
                            hte hteVar = mteVar.W;
                            z77 messageObject = hteVar instanceof hc2 ? ((hc2) hteVar).getMessageObject() : null;
                            if (messageObject != null && mteVar.q() != null) {
                                mteVar.H(mteVar.u, mteVar.v, messageObject);
                                mteVar.e(true);
                            }
                        }
                        mteVar.t();
                    } else if (itemId == 16908320) {
                        mteVar.C();
                        mteVar.t();
                    } else if (itemId == 16908322) {
                        mteVar.G();
                        mteVar.t();
                    } else {
                        mteVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((xv3) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, android.R.id.copy, 0, android.R.string.copy);
                menu.add(0, R.id.menu_quote, 1, rf6.M0(2131745971, null));
                menu.add(0, 3, 2, rf6.M0(2131743369, null));
                menu.add(0, android.R.id.cut, 3, android.R.string.cut);
                menu.add(0, android.R.id.paste, 4, android.R.string.paste);
                menu.add(0, android.R.id.selectAll, 5, android.R.string.selectAll);
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        switch (this.a) {
            case 0:
                ((xv3) this.c).F();
                ((ActionMode.Callback) this.b).onDestroyActionMode(actionMode);
                break;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Context context;
        ClipboardManager clipboardManager;
        boolean z;
        mte mteVar;
        hte hteVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(R.id.menu_quote);
                if (findItem != null) {
                    findItem.setVisible(((mte) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(android.R.id.copy);
                if (findItem2 != null) {
                    findItem2.setVisible(((mte) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(android.R.id.selectAll);
                if (findItem3 != null && (hteVar = (mteVar = (mte) this.c).W) != null) {
                    CharSequence r = mteVar.r(hteVar, false);
                    if (!((mte) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((mte) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        mte mteVar2 = (mte) this.c;
                        if (mteVar2.Z || (mteVar2.u <= 0 && mteVar2.v >= r.length() - 1)) {
                            findItem3.setVisible(false);
                        } else {
                            findItem3.setVisible(true);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(android.R.id.cut);
                if (findItem4 != null) {
                    findItem4.setVisible(((mte) this.c) instanceof cm9);
                }
                MenuItem findItem5 = menu.findItem(android.R.id.paste);
                if (findItem5 != null) {
                    mte mteVar3 = (mte) this.c;
                    if (mteVar3 instanceof cm9) {
                        try {
                            lte lteVar = mteVar3.C;
                            context = lteVar != null ? lteVar.getContext() : a.b;
                        } catch (Exception unused) {
                        }
                        if (context != null && (clipboardManager = (ClipboardManager) context.getSystemService("clipboard")) != null) {
                            if (clipboardManager.hasPrimaryClip()) {
                                z = true;
                                findItem5.setVisible(z);
                            }
                        }
                    }
                    z = false;
                    findItem5.setVisible(z);
                }
                mte mteVar4 = (mte) this.c;
                if (mteVar4.k0 != null) {
                    Pattern pattern = t26.a;
                    if (mteVar4.q() != null) {
                        t26.b(((mte) this.c).q().toString(), new yse(this, menu), new yse(this, menu), false);
                        return true;
                    }
                }
                this.b = null;
                b(menu);
                return true;
        }
    }

    public uv3(xv3 xv3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = xv3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}

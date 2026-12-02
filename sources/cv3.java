// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class cv3 implements ActionMode.Callback {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public cv3(srb srbVar) {
        this.a = (byte) 1;
        this.c = srbVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        ue6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        findItem.setVisible((((srb) this.c).k0 == null || ((String) this.b) == null || zi9.c0().contains((String) this.b)) ? false : true);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((fv3) obj).H(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                srb srbVar = (srb) obj;
                pbb pbbVar = srbVar.m0;
                if (srbVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (srbVar.w() && srbVar.a()) {
                            if (!srbVar.B()) {
                                CharSequence q = srbVar.q();
                                if (q != null) {
                                    gl.g(q);
                                }
                            }
                            srbVar.t();
                            srbVar.e(true);
                            w5f w5fVar = srbVar.D;
                            if (w5fVar != null) {
                                w5fVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!srbVar.I() && (r = srbVar.r(srbVar.W, false)) != null) {
                            srbVar.u = 0;
                            srbVar.v = r.length();
                            srbVar.t();
                            srbVar.v();
                            gl.r(pbbVar);
                            gl.d3(pbbVar);
                        }
                    } else if (itemId == 3) {
                        if (srbVar.k0 != null) {
                            String language = ue6.D0().y.getLanguage();
                            vs vsVar = srbVar.k0;
                            CharSequence q2 = srbVar.q();
                            String str = (String) this.b;
                            pbb pbbVar2 = new pbb(this, (byte) 23);
                            o oVar = vsVar.a;
                            w8c.L0(oVar.M, oVar.N, str, language, q2, null, pbbVar2);
                        }
                        srbVar.t();
                    } else if (itemId == R.id.menu_quote) {
                        if (srbVar.w()) {
                            nrb nrbVar = srbVar.W;
                            z77 messageObject = nrbVar instanceof yc2 ? ((yc2) nrbVar).getMessageObject() : null;
                            if (messageObject != null && srbVar.q() != null) {
                                srbVar.H(srbVar.u, srbVar.v, messageObject);
                                srbVar.e(true);
                            }
                        }
                        srbVar.t();
                    } else if (itemId == 16908320) {
                        srbVar.C();
                        srbVar.t();
                    } else if (itemId == 16908322) {
                        srbVar.G();
                        srbVar.t();
                    } else {
                        srbVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((fv3) this.c).F();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, android.R.id.copy, 0, android.R.string.copy);
                menu.add(0, R.id.menu_quote, 1, ue6.M0(2131746154, null));
                menu.add(0, 3, 2, ue6.M0(2131743598, null));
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
                ((fv3) this.c).E();
                ((ActionMode.Callback) this.b).onDestroyActionMode(actionMode);
                break;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Context context;
        ClipboardManager clipboardManager;
        boolean z;
        srb srbVar;
        nrb nrbVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(R.id.menu_quote);
                if (findItem != null) {
                    findItem.setVisible(((srb) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(android.R.id.copy);
                if (findItem2 != null) {
                    findItem2.setVisible(((srb) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(android.R.id.selectAll);
                if (findItem3 != null && (nrbVar = (srbVar = (srb) this.c).W) != null) {
                    CharSequence r = srbVar.r(nrbVar, false);
                    if (!((srb) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((srb) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        srb srbVar2 = (srb) this.c;
                        if (srbVar2.Z || (srbVar2.u <= 0 && srbVar2.v >= r.length() - 1)) {
                            findItem3.setVisible(false);
                        } else {
                            findItem3.setVisible(true);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(android.R.id.cut);
                if (findItem4 != null) {
                    findItem4.setVisible(((srb) this.c) instanceof wm9);
                }
                MenuItem findItem5 = menu.findItem(android.R.id.paste);
                if (findItem5 != null) {
                    srb srbVar3 = (srb) this.c;
                    if (srbVar3 instanceof wm9) {
                        try {
                            rrb rrbVar = srbVar3.C;
                            context = rrbVar != null ? rrbVar.getContext() : a.b;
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
                srb srbVar4 = (srb) this.c;
                if (srbVar4.k0 == null || srbVar4.q() == null) {
                    this.b = null;
                    b(menu);
                } else {
                    mxe.b(((srb) this.c).q().toString(), new erb(this, menu), new erb(this, menu), false);
                }
                return true;
        }
    }

    public cv3(fv3 fv3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = fv3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}

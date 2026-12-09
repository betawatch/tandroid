// default package

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class db1 implements t26, Serializable {
    public static final Object NO_RECEIVER = cb1.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient t26 reflected;
    private final String signature;

    public db1(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // t26
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // t26
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public t26 compute() {
        t26 t26Var = this.reflected;
        if (t26Var != null) {
            return t26Var;
        }
        t26 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public t26 computeReflected() {
        vg9.a.getClass();
        return this;
    }

    @Override // s26
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public u26 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return vg9.a(cls);
        }
        vg9.a.getClass();
        return new g28(cls);
    }

    @Override // t26
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract t26 getReflected();

    @Override // t26
    public y26 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // t26
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // t26
    public z26 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // t26
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // t26
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // t26
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
